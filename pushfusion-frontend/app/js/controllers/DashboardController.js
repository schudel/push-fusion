'use strict';

PushFusionApp.controller('DashboardController', function($rootScope, $scope, PushFusionDataService) {
    $scope.$on('$viewContentLoaded', function() {   
        // initialize core components
        Metronic.initAjax();
    });

    // set sidebar closed and body solid layout mode
    $rootScope.settings.layout.pageBodySolid = true;
    $rootScope.settings.layout.pageSidebarClosed = false;

    PushFusionDataService.getDashboard().then(function(response) {
        $scope.dashboard = response.data;
        console.log(response.data);
    }).catch(function(error) {
        console.log('An error occurred!', error);
    });
});