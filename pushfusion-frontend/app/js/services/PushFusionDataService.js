/**
 * Created by Benjamin Schudel on 03.05.2015.
 */
PushFusionApp.provider('PushFusionDataService', function() {

    var baseUrl = 'http://localhost:8080/pushfusion-api';

    // configuration function
    this.setBaseUrl = function(_baseUrl) {
        baseUrl = _baseUrl;
    };

    this.$get = function($http) {
        // private implementation
        function getDashboard() {
            //return $http.get(baseUrl + '/dashboard');
            return $http.get(baseUrl + '/dashboard');
        }

        function getDashboard2() {
            //return $http.get(baseUrl + '/dashboard2');
            return $http.get(baseUrl + '/dashboard2');
        }

        // revealing module
        return {
            getDashboard: getDashboard,
            getDashboard2: getDashboard2
        };
    };
});