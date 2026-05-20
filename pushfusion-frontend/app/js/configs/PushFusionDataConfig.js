/**
 * Created by Benjamin Schudel on 03.05.2015.
 */
PushFusionApp.config(function(PushFusionDataService, $httpProvider) {
    //Enable cross domain calls
    $httpProvider.defaults.useXDomain = true;
    delete $httpProvider.defaults.headers.common['X-Requested-With'];
    PushFusionDataService.setBaseUrl('http://localhost:8080/pushfusion-web/rest');
});