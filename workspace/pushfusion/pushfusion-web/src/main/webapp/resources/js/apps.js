/*
function getAppByUuid(uuid, titlename) {
	var url = document.URL + "/get";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:'uuid='+uuid,
		success: function(response){
			$("#appdetailstitle").text(titlename);
			$("#mainelements #uuid").val(response.uuid);
			$("#mainelements #name").val(response.name);
			$("#mainelements #description").val(response.description);
			// open Modal dialog
			$('#basic-modal-content').modal();
		},
		error: function(){						
			alert('Error while request..');
		}
	});
}

function getConfigsByUuid(uuid, tab) {
	var url = document.URL + "/get";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:'uuid='+uuid,
		success: function(response){
			if(response.iOsAppConfiguration != null) {
				$("#iOsAppConfiguration #p12Production").val(response.iOsAppConfiguration.p12Production);
				$("#iOsAppConfiguration #p12Sandbox").val(response.iOsAppConfiguration.p12Sandbox);
				$("#iOsAppConfiguration #p12ProductionPassword").val(response.iOsAppConfiguration.p12ProductionPassword);
				$("#iOsAppConfiguration #p12SandboxPassword").val(response.iOsAppConfiguration.p12SandboxPassword);
			}
			else{
				$("#iOsAppConfiguration #p12Production").val("");
				$("#iOsAppConfiguration #p12Sandbox").val("");
				$("#iOsAppConfiguration #p12ProductionPassword").val("");
				$("#iOsAppConfiguration #p12SandboxPassword").val("");
			}
			if(response.androidAppConfiguration != null){
				$("#androidAppConfiguration #senderId").val(response.androidAppConfiguration.senderId);
			}
			else{
				$("#androidAppConfiguration #senderId").val("");
			}
			if(response.windowsPhoneAppConfiguration != null){
				$("#windowsPhoneAppConfiguration #pushChannelName").val(response.windowsPhoneAppConfiguration.pushChannelName);
			}
			else{
				$("#windowsPhoneAppConfiguration #pushChannelName").val("");
			}
			// change tab
			var tabs = jQuery("ul.tabs").data("tabs");
			if(new String(tab).valueOf() == new String("ios").valueOf()){
				tabs.click(0);
			}
			else if(new String(tab).valueOf() == new String("android").valueOf()){
				tabs.click(1);		
			}
			else if(new String(tab).valueOf() == new String("windowsphone").valueOf()){
				tabs.click(2);
			}
			// open Modal dialog
			$('#config-modal-content').modal();
		},
		error: function(){						
			alert('Error while request..');
		}
	});
}
*/
function clearAppDetails(titlename) {
	$("#appdetailstitle").text(titlename);
	$("#mainelements #uuid").val(guid());
	$("#mainelements #name").val("");
	$("#mainelements #description").val("");
	$("#mainelements #imageData").val("");
	$('#imageUpResult').html('');
	
	$("#iOsAppConfiguration #p12Data").val("");
	$("#iOsAppConfiguration #p12SandboxData").val("");
	$("#iOsAppConfiguration #p12ProductionPassword").val("");
	$("#iOsAppConfiguration #p12SandboxPassword").val("");
	$('#p12Production').html('');
	$('#p12Sandbox').html('');
	
	$("#androidAppConfiguration #senderId").val("");
	
	$("#windowsPhoneAppConfiguration #pushChannelName").val("");
	// open Modal dialog
	$('#basic-modal-content').modal();
	
	$("#mainelements #responseMessage").val("");	
}

function saveMainApp() {
	var url = document.URL + "/save";
	var $form = $("#mainelements");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			closeModal();
			location.reload();	
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function saveIosConf() {
	if(validateConfFields() == false){
		return;
	}
	var url = document.URL + "/saveiosconf";
	var $form = $("#iOsAppConfiguration");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			closeModal();
			location.reload();	
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function saveAndroidConf() {
	var url = document.URL + "/saveandroidconf";
	var $form = $("#androidAppConfiguration");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			closeModal();
			location.reload();	
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function saveWindowsPhoneConf() {
	var url = document.URL + "/savewindowsphoneconf";
	var $form = $("#windowsPhoneAppConfiguration");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			closeModal();
			location.reload();	
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function closeModal(){
	$.modal.close();
}

function confirmDelete(uuid){
	$("#delete-modal-content-"+uuid).modal();
}

function deleteApp(uuid) {
	var url = document.URL + "/delete";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+uuid,
		success: function(response){
			//$("#mainelements #responseMessage").val("Successfully saved!");
			closeModal();
			location.reload();
		},
		error: function(){						
			//$("#mainelements #responseMessage").val("Error while request..");
			closeModal();
			alert("Error");
		}
	});
}

function deleteIosConf() {
	var url = document.URL + "/deleteiosconf";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+$("#iOsAppConfiguration #uuid").val(),
		success: function(response){
			//$("#mainelements #responseMessage").val("Successfully saved!");
			closeModal();
			location.reload();
		},
		error: function(){						
			//$("#mainelements #responseMessage").val("Error while request..");
			closeModal();
			alert("Error");
		}
	});
}

function deleteAndroidConf() {
	var url = document.URL + "/deleteandroidconf";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+$("#androidAppConfiguration #uuid").val(),
		success: function(response){
			//$("#mainelements #responseMessage").val("Successfully saved!");
			closeModal();
			location.reload();
		},
		error: function(){						
			//$("#mainelements #responseMessage").val("Error while request..");
			closeModal();
			alert("Error");
		}
	});
}

function deleteWindowsPhoneConf() {
	var url = document.URL + "/deletewindowsphoneconf";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+$("#windowsPhoneAppConfiguration #uuid").val(),
		success: function(response){
			//$("#mainelements #responseMessage").val("Successfully saved!");
			closeModal();
			location.reload();
		},
		error: function(){						
			//$("#mainelements #responseMessage").val("Error while request..");
			closeModal();
			alert("Error");
		}
	});
}

function archiveApp(uuid) {
	var url = document.URL + "/archive";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+uuid,
		success: function(response){
			//$("#mainelements #responseMessage").val("Successfully saved!");
			closeModal();
			location.reload();
		},
		error: function(){						
			//$("#mainelements #responseMessage").val("Error while request..");
			closeModal();
			alert("Error");
		}
	});
}

var guid = (function() {
	  function s4() {
	    return Math.floor((1 + Math.random()) * 0x10000)
	               .toString(16)
	               .substring(1);
	  }
	  return function() {
	    return s4() + s4() + '-' + s4() + '-' + s4() + '-' +
	           s4() + '-' + s4() + s4() + s4();
	  };
	})();

//Upload Logo using FormData() object
function uploadImageData(){
  $('#imageUpResult').html('');
  var oMyForm = new FormData();
  var file = document.getElementById('file');
  oMyForm.append("file", file.files[0]);
  $.ajax({
	    url: document.URL + "/upload",
	    data: oMyForm,
	    dataType: 'text',
	    processData: false,
	    contentType: false,
	    type: 'POST',
	    success: function(data){
	    	if(!data){
				$('#imageUpResult').html('Choose a valid File').css("color","#ff0000");
	    	}else{
	    		var filesize = file.files[0].size;
    			if(filesize > 102400){
    				$('#imageUpResult').html('File bigger than 100K.<br/>Your file is: '+ Math.floor(filesize/1024) + 'K').css("color","#ff0000");		
    			}else{
			    	$('#imageUpResult').html('<img id="appthumb" src="data:image/png;base64,' + data + '"/><br/>');
			    	$('#mainelements #imageData').val(data);
    			}
	    	}
	    },
	    error: function(){
	    	alert("Cannot upload image");
	    }
  }); 
}

//Upload p12Sandbox File using FormData() object
function uploadP12SandboxData(){
  $('#sandboxUpResult').html('');
  var oMyForm = new FormData();
  var file = document.getElementById('p12Sandbox');
  oMyForm.append("p12Sandbox", file.files[0]);
  $.ajax({
	    url: document.URL + "/upload",
	    data: oMyForm,
	    dataType: 'text',
	    processData: false,
	    contentType: false,
	    type: 'POST',
	    success: function(data){
	    	if(!data){
				//$('#uploadMessage').html('<s:message code="upload.dataempty" />');
				$('#sandboxUpResult').html('Choose a valid File').css("color","#ff0000");
			}else{
				var filesize = file.files[0].size;
    			if(filesize > 102400){
       				$('#sandboxUpResult').html('File bigger than 100K.<br/>Your file is: '+ Math.floor(filesize/1024) + 'K').css("color","#ff0000");
    			}else{
			    	$('#sandboxUpResult').html('Chosen File is valid').css("color","#65c833");
			    	document.getElementById("p12SandboxData").setAttribute("value", data);
    			}
	    	}
	    },
	    error: function(){
	    	alert("Cannot upload .p12 File");
	    }
  }); 
}

//upload using FormData() object
function uploadP12Data(){
  $('#p12UpResult').html('');
  var oMyForm = new FormData();
  var file = document.getElementById('p12Production');
  oMyForm.append("p12Production", file.files[0]);
  $.ajax({
	    url: document.URL + "/upload",
	    data: oMyForm,
	    dataType: 'text',
	    processData: false,
	    contentType: false,
	    type: 'POST',
	    success: function(data){
	    	if(!data){
				$('#p12UpResult').html('Choose a valid File').css("color","#ff0000");
	    	}else{
	    		var filesize = file.files[0].size;
    			if(filesize > 102400){
    				$('#p12UpResult').html('File bigger than 100K.<br/>Your file is: '+ Math.floor(filesize/1024) + 'K').css("color","#ff0000");
    			}else{
			    	$('#p12UpResult').html('Chosen File is valid').css("color","#65c833");
			    	document.getElementById("p12Data").setAttribute("value", data);
    			}
	    	}
	    },
	    error: function(){
	    	alert("Cannot upload .p12 File");
	    }
  }); 
}

function setAppValues(uuid, name, description, image, titlename){
	$("#appdetailstitle").text(titlename);
	$("#mainelements #uuid").val(uuid);
	$("#mainelements #name").val(name);
	$("#mainelements #description").val(description);
	$("#mainelements #imageData").val(image);
	$('#imageUpResult').html('<img id="appthumb" src="data:image/png;base64,' + image + '"/><br/>');
	// open Modal dialog
	$('#basic-modal-content').modal();
}

function setiosConfigValues(appuuid, iosuuid, p12Sandbox, p12Production, p12SandboxPassword, p12ProductionPassword){
	$("#iOsAppConfiguration #uuid").val(appuuid);
	$("#iOsAppConfiguration #p12Data").val(p12Production);
	$("#iOsAppConfiguration #p12SandboxData").val(p12Sandbox);
	$("#iOsAppConfiguration #p12ProductionPassword").val(p12ProductionPassword);
	$("#iOsAppConfiguration #p12SandboxPassword").val(p12SandboxPassword);
	if(p12Production == ''){
		$('#p12UpResult').html('No p12 production file').css('color','#ff0000');
	}else{
		$('#p12UpResult').html('Existing p12 production file').css("color","#65c833");		
	}
	if(p12Sandbox == ''){
		$('#sandboxUpResult').html('No p12 sandbox file').css('color','#ff0000');
	}else{
		$('#sandboxUpResult').html('Existing p12 sandbox file').css("color","#65c833");	
	}
	// open Modal dialog
	$('#iosconfig-modal-content').modal();
}

function setAndroidConfigValues(appuuid, androiduuid, senderId){
	$("#androidAppConfiguration #uuid").val(appuuid);
	$("#androidAppConfiguration #senderId").val(senderId);
	// open Modal dialog
	$('#androidconfig-modal-content').modal();
}

function setWindowsPhoneConfigValues(appuuid, windowsphoneuuid, pushChannelName){
	$("#windowsPhoneAppConfiguration #uuid").val(appuuid);
	$("#windowsPhoneAppConfiguration #pushChannelName").val(pushChannelName);
	// open Modal dialog
	$('#windowsphoneconfig-modal-content').modal();
}

function validateConfFields(){
	var p12prodfile = $.trim($("#p12Production").val());
	if(p12prodfile.length == 0) {
		$("#confValidation").html("No p12 production file!");
		return false;
	}
	var p12sandfile = $.trim($("#p12Sandbox").val());
	if(p12sandfile.length == 0) {
		$("#confValidation").html("No p12 sandbox file!");
		return false;
	}	
	var p12prodpwd = $.trim($("#p12ProductionPassword").val());
	if(p12prodpwd.length == 0) {
		$("#confValidation").html("No p12 production password set!");
		return false;
	}
	var p12sandpwd = $.trim($("#p12SandboxPassword").val());
	if(p12sandpwd.length == 0) {
		$("#confValidation").html("No p12 sandbox password set!");
		return false;
	}	
	return true;
}