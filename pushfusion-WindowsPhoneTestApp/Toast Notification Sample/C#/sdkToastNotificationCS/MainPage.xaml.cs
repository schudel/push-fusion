using System;
using System.Net;
using System.Windows;
using Microsoft.Phone.Controls;
using Microsoft.Phone.Notification;
using System.Text;
using System.Threading.Tasks;
using Windows.Devices.Geolocation;
using Microsoft.Phone.Info;
using Windows.Phone.System.Analytics;
using Microsoft.Phone.Net.NetworkInformation;
using System.IO.IsolatedStorage;

namespace sdkToastNotificationCS
{
    public partial class MainPage : PhoneApplicationPage
    {
        //variable for Geo Location
        String latitude;
        String longitude;

        /// <summary>
        /// MainPage constructor
        /// </summary>
        public MainPage()
        {
            /// Holds the push channel that is created or found.
            HttpNotificationChannel pushChannel;

            // The name of our push channel.
            string channelName = "ToastSampleChannel";

            //Initilize Variables
            latitude = "0";
            longitude = "0";

            InitializeComponent();

            // Try to find the push channel.
            pushChannel = HttpNotificationChannel.Find(channelName);

            // If the channel was not found, then create a new connection to the push service.
            if (pushChannel == null)
            {
                pushChannel = new HttpNotificationChannel(channelName);

                // Register for all the events before attempting to open the channel.
                pushChannel.ChannelUriUpdated += new EventHandler<NotificationChannelUriEventArgs>(PushChannel_ChannelUriUpdated);
                pushChannel.ErrorOccurred += new EventHandler<NotificationChannelErrorEventArgs>(PushChannel_ErrorOccurred);

                // Register for this notification only if you need to receive the notifications while your application is running.
                ///pushChannel.ShellToastNotificationReceived += new EventHandler<NotificationEventArgs>(PushChannel_ShellToastNotificationReceived);

                pushChannel.Open();

                // Bind this new channel for toast events.
                pushChannel.BindToShellToast();

            }
            else
            {
                // The channel was already open, so just register for all the events.
                pushChannel.ChannelUriUpdated += new EventHandler<NotificationChannelUriEventArgs>(PushChannel_ChannelUriUpdated);
                pushChannel.ErrorOccurred += new EventHandler<NotificationChannelErrorEventArgs>(PushChannel_ErrorOccurred);

                // Register for this notification only if you need to receive the notifications while your application is running.
                ///pushChannel.ShellToastNotificationReceived += new EventHandler<NotificationEventArgs>(PushChannel_ShellToastNotificationReceived);

            }
            //Register the Device on Server
            RegisterDevice(pushChannel.ChannelUri.ToString());
        }

        /// <summary>
        /// Event handler for register Device on PushFusion-Webserver.
        /// </summary>
        /// /// <param name="sender"></param>
        /// <param name="e"></param>
        private void RegisterDevice(string channelUri)
        {
            // get Device Informations
            String platform = Environment.OSVersion.Platform.ToString();
            String osVersion = Environment.OSVersion.Version.ToString();
            String firmware = DeviceStatus.DeviceFirmwareVersion;
            String hwVersion = DeviceStatus.DeviceHardwareVersion;
            String manufacture = DeviceStatus.DeviceManufacturer;
            String deviceName = DeviceStatus.DeviceName;
            String totalMemory = DeviceStatus.DeviceTotalMemory.ToString();
            // static app Id -> generated from PushFusion Service
            String appId = "10010398-ccdf-4f3c-8c21-0165ea43f2f2"; 

            // get DeviceExtendedProperties
            object originalMobileOperatorName;
            DeviceExtendedProperties.TryGetValue("OriginalMobileOperatorName", out originalMobileOperatorName);
            object deviceUniqueId;
            DeviceExtendedProperties.TryGetValue("DeviceUniqueId", out deviceUniqueId);
            Byte[] bId = (Byte[])deviceUniqueId;
            String id = BitConverter.ToString(bId).Replace("-", string.Empty);

            //open Funktion for send the Geolocazion Informations to the Server
            OneShotLocation(id);

            // put Uri and Informations together
            string pushFusionUri = "http://pushfusion.com/pushfusion-web/rest/device/registerwindowsphonedevice/?" +
            "pushChannelUri=" + channelUri + "&" + "manufacturer=" + manufacture + "&" +
            "deviceName=" + deviceName + "&" + "firmwareVersion=" + firmware + "&" +
            "hardwareVersion=" + hwVersion + "&" + "totalMemory=" + totalMemory + "&" +
            "platform=" + platform + "&" + "osVersion=" + osVersion + "&" +
            "originalMobileOperaterName=" + originalMobileOperatorName.ToString() + "&" +
            "deviceUniqueId=" + id + "&" + "appId=" + appId + "&" +
            // SECURITY: Replace CHANGE_ME values before use. Never commit real credentials.
            "j_username=CHANGE_ME&j_password=CHANGE_ME";

            // register Uri and Device-Informations on PushFusion-Webserver
            HttpWebRequest registerInformations = (HttpWebRequest)HttpWebRequest.Create(pushFusionUri);
            registerInformations.ContentType = "application/x-www-form-urlencoded";
            registerInformations.Method = "POST";
            registerInformations.BeginGetResponse(GetPushFusionCallback, registerInformations);
        }

        /// <summary>
        /// Event handler for get response from PushFusion-Webserver.
        /// </summary>
        /// /// <param name="sender"></param>
        /// <param name="e"></param>
        void GetPushFusionCallback(IAsyncResult result)
        {
            HttpWebRequest request = result.AsyncState as HttpWebRequest;
            if (request != null)
            {
                try
                {
                    WebResponse response = request.EndGetResponse(result);
                    
                }
                catch (WebException e)
                {
                    Console.Write(e.Data);
                    return;
                }
            }
        }

        /// <summary>
        /// Event handler for when the push channel Uri is updated.
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        void PushChannel_ChannelUriUpdated(object sender, NotificationChannelUriEventArgs e)
        {

            Dispatcher.BeginInvoke(() =>
            {
                // Update Uri on PushFusion Webserver
                RegisterDevice(e.ChannelUri.ToString());
            });
        }

        /// <summary>
        /// Event handler for when a push notification error occurs.
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        void PushChannel_ErrorOccurred(object sender, NotificationChannelErrorEventArgs e)
        {
            // Error handling logic for your particular application would be here.
            Dispatcher.BeginInvoke(() =>
                MessageBox.Show(String.Format("A push notification {0} error occurred.  {1} ({2}) {3}",
                    e.ErrorType, e.Message, e.ErrorCode, e.ErrorAdditionalData))
                    );
        }

        /// <summary>
        /// Event handler for when a toast notification arrives while your application is running.  
        /// The toast will not display if your application is running so you must add this
        /// event handler if you want to do something with the toast notification.
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        void PushChannel_ShellToastNotificationReceived(object sender, NotificationEventArgs e)
        {
            StringBuilder message = new StringBuilder();
            string relativeUri = string.Empty;

            message.AppendFormat("Received Toast {0}:\n", DateTime.Now.ToShortTimeString());

            // Parse out the information that was part of the message.
            foreach (string key in e.Collection.Keys)
            {
                message.AppendFormat("{0}: {1}\n", key, e.Collection[key]);

                if (string.Compare(
                    key,
                    "wp:Param",
                    System.Globalization.CultureInfo.InvariantCulture,
                    System.Globalization.CompareOptions.IgnoreCase) == 0)
                {
                    relativeUri = e.Collection[key];
                }
            }

            // Display a dialog of all the fields in the toast.
            Dispatcher.BeginInvoke(() => MessageBox.Show(message.ToString()));

        }

        /// <summary>
        /// Navigate to page 2 button clicked event handler
        /// </summary>
        /// <param name="sender"></param>
        /// <param name="e"></param>
        private void buttonNavigate_Click(object sender, RoutedEventArgs e)
        {
            this.NavigationService.Navigate(new Uri("/Page2.xaml?NavigatedFrom=Main Page", UriKind.Relative));
        }

        protected override void OnNavigatedTo(System.Windows.Navigation.NavigationEventArgs e)
        {
            if (IsolatedStorageSettings.ApplicationSettings.Contains("LocationConsent"))
            {
                // User has opted in or out of Location
                return;
            }
            else
            {
                MessageBoxResult result =
                    MessageBox.Show("This app accesses your phone's location. Is that ok?",
                    "Location",
                    MessageBoxButton.OKCancel);

                if (result == MessageBoxResult.OK)
                {
                    IsolatedStorageSettings.ApplicationSettings["LocationConsent"] = true;
                }
                else
                {
                    IsolatedStorageSettings.ApplicationSettings["LocationConsent"] = false;
                }

                IsolatedStorageSettings.ApplicationSettings.Save();
           }
        }

        private async void OneShotLocation(string deviceUniqueId)
        {
            if ((bool)IsolatedStorageSettings.ApplicationSettings["LocationConsent"] != true)
            {
                // The user has opted out of Location.
                return;
            }

            Geolocator geolocator = new Geolocator();
            geolocator.DesiredAccuracyInMeters = 50;

            try
            {
                Geoposition geoposition = await geolocator.GetGeopositionAsync(
                    maximumAge: TimeSpan.FromMinutes(5),
                    timeout: TimeSpan.FromSeconds(10)
                    );

                // get Latitude and Longtitude
                latitude = geoposition.Coordinate.Latitude.ToString();
                longitude = geoposition.Coordinate.Longitude.ToString();

                // put Geo Informations together
                string pushFusionGeolocation = "http://pushfusion.com/pushfusion-web/rest/device/updatewindowsphonegeolocation/?" +
                "latitude=" + latitude + "&" + "longitude=" + longitude + "&" +
                // SECURITY: Replace CHANGE_ME values before use. Never commit real credentials.
                "deviceUniqueId=" + deviceUniqueId + "&" + "j_username=CHANGE_ME&j_password=CHANGE_ME";

                // register Geo-Informations on PushFusion-Webserver
                HttpWebRequest registerGeolocation = (HttpWebRequest)HttpWebRequest.Create(pushFusionGeolocation);
                registerGeolocation.ContentType = "application/x-www-form-urlencoded";
                registerGeolocation.Method = "POST";
                registerGeolocation.BeginGetResponse(GetPushFusionCallback, registerGeolocation);
            }
            catch (Exception ex)
            {
                if ((uint)ex.HResult == 0x80004004)
                {
                    // the application does not have the right capability or the location master switch is off
                }
                else
                {
                    // something else happened acquring the location
                }
            }
        }
    }
}
