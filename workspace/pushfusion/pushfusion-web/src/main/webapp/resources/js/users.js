function showUser(titlename) {
	$("#userdetailstitle").text(titlename);
	// Clear form
	$("#userDetails #uuid").val(guid());
	$('#userDetails #originalPassword').val("");
	$("#userDetails #firstname").val("");
	$("#userDetails #lastname").val("");
	$("#userDetails #email").val("");
	$("#userDetails #username").val("");
	$("#userDetails #password").val("");
	$("#userDetails #password2").val("");
	// open Modal dialog
	$('#user-modal-content').modal();
}

function editUser(uuid, firstname, lastname, email, username, password, titlename) {
	$("#userdetailstitle").text(titlename);
	$("#userDetails #uuid").val(uuid);
	$('#userDetails #originalPassword').val(password);
	$("#userDetails #firstname").val(firstname);
	$("#userDetails #lastname").val(lastname);
	$("#userDetails #email").val(email);
	$("#userDetails #username").val(username);
	//$("#userDetails #password").val(password);
	//$("#userDetails #password2").val(password);
	// open Modal dialog
	$('#user-modal-content').modal();
}

function saveUser() {
	if(validateUserFields() == false){
		return;
	}
	var url = document.URL + "/save";
	var $form = $("#userDetails");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			if(response) {
				closeModal();
				location.reload();	
			}
			$("#userDetails #responseMessage").html("Username already exists!");
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function saveProfile() {
	if(validateProfileFields() == false){
		return;
	}
	var url = document.URL + "/save";
	var $form = $("#profileDetails");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			if(response) {
				$("#profileDetails #responseMessage").html("Profile has been updated successfully.");
			}
			else {
				$("#profileDetails #responseMessage").html("Username already exists!");
			}
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function deleteUser(uuid) {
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

function showRoles(uuid, roles) {
	$('#roles-modal-content #uuid').val(uuid);
	var roleString = roles.slice(0, - 1);
	var split = roleString.split(",");
	$('#roles-modal-content input:checkbox').removeAttr('checked');
	for(var i = 0; i < split.length; i++){
		$("#"+ split[i]).prop('checked', true);
	}
	// open Modal dialog
	$('#roles-modal-content').modal();
}

function saveRoles() {
	var roles = "uuid="+ $('#roles-modal-content #uuid').val() +"&roles=";
	$("#roles-modal-content input[type='checkbox']:checked").each(
	function() {
		roles = roles + $(this).attr('id') + ",";
	});
	var url = document.URL + "/saveroles";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data: roles,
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

function showRole(titlename) {
	$("#roledetailstitle").text(titlename);
	// Clear form
	$("#roleDetails #uuid").val(guid());
	$('#roleDetails #name').val("");
	$("#roleDetails #description").val("");
	// open Modal dialog
	$('#role-modal-content').modal();
}

function editRole(uuid, name, description, titlename) {
	$("#roledetailstitle").text(titlename);
	$("#roleDetails #uuid").val(uuid);
	$('#roleDetails #name').val(name);
	$("#roleDetails #description").val(description);
	// open Modal dialog
	$('#role-modal-content').modal();
}

function saveRole() {
	if(validateRoleFields() == false){
		return;
	}
	var url = document.URL + "/saverole";
	var $form = $("#roleDetails");
	var serializedAppData = $form.serialize();
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:serializedAppData,
		success: function(response){
			if(response) {
				closeModal();
				location.reload();	
			}
			$("#roleDetails #responseMessage").html("Role already exists!");
		},
		error: function(){						
			closeModal();
			alert("Error");
		}
	});
}

function deleteRole(uuid) {
	var url = document.URL + "/deleterole";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data:"uuid="+uuid,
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

function showPermissions(uuid, permissions) {
	$('#permissions-modal-content #uuid').val(uuid);
	var permissionString = permissions.slice(0, - 1);
	var split = permissionString.split(",");
	$('#permissions-modal-content input:checkbox').removeAttr('checked');
	for(var i = 0; i < split.length; i++){
		$("#"+ split[i]).prop('checked', true);
	}
	// open Modal dialog
	$('#permissions-modal-content').modal();
}

function savePermissions() {
	var permissions = "uuid="+ $('#permissions-modal-content #uuid').val() +"&permissions=";
	$("#permissions-modal-content input[type='checkbox']:checked").each(
	function() {
		permissions = permissions + $(this).attr('id') + ",";
	});
	var url = document.URL + "/savepermissions";
	$.ajax({
		type: "post",
		url: url,
		cache: false,				
		data: permissions,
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

function validateUserFields(){
	var username = $.trim($("#userDetails #username").val());
	if(username.length == 0) {
		$("#userDetails #responseMessage").html("No username!");
		return false;
	}	
	var email = $.trim($("#userDetails #email").val());
	if(email.length == 0 || !validateEmail(email)) {
		$("#userDetails #responseMessage").html("No valid email address!");
		return false;
	}
	var originalPassword = $("#userDetails #originalPassword").val();
	var password = $.trim($("#userDetails #password").val());
	if(password.length == 0 && originalPassword == 0) {
		$("#userDetails #responseMessage").html("No Password!");
		return false;
	}
	var password2 = $.trim($("#userDetails #password2").val());
	if(password2.length == 0 && password.length > 0) {
		$("#userDetails #responseMessage").html("Repeate Password!");
		return false;
	}
	if(password != password2) {
		$("#userDetails #responseMessage").html("Password and Repeated-Password are not equal!");
		return false;
	}
	if(password.length < 6 && originalPassword == 0) {
		$("#userDetails #responseMessage").html("Password to short. Minimum 6 characters!");
		return false;
	}
	return true;
}

function validateRoleFields(){
	var username = $.trim($("#roleDetails #name").val());
	if(username.length == 0) {
		$("#roleDetails #responseMessage").html("No name!");
		return false;
	}	
	var description = $.trim($("#roleDetails #description").val());
	if(description.length == 0) {
		$("#roleDetails #responseMessage").html("No description!");
		return false;
	}	
	return true;
}

function validateProfileFields() {
	var username = $.trim($("#profileDetails #username").val());
	if(username.length == 0) {
		$("#profileDetails #responseMessage").html("No username!");
		return false;
	}	
	var email = $.trim($("#profileDetails #email").val());
	if(email.length == 0 || !validateEmail(email)) {
		$("#profileDetails #responseMessage").html("No valid email address!");
		return false;
	}
	var password = $.trim($("#profileDetails #password").val());
	var password2 = $.trim($("#profileDetails #password2").val());
	if(password != password2) {
		$("#profileDetails #responseMessage").html("Password and Repeated-Password are not equal!");
		return false;
	}
	if(password.length < 6 && password.length > 0) {
		$("#profileDetails #responseMessage").html("Password to short. Minimum 6 characters!");
		return false;
	}
	return true;
}

function validateEmail(email) { 
    var re = /^(([^<>()[\]\\.,;:\s@\"]+(\.[^<>()[\]\\.,;:\s@\"]+)*)|(\".+\"))@((\[[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\.[0-9]{1,3}\])|(([a-zA-Z\-0-9]+\.)+[a-zA-Z]{2,}))$/;
    return re.test(email);
}

function closeModal(){
	$.modal.close();
}

function confirmDelete(uuid){
	$("#delete-modal-content-"+uuid).modal();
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

function sleep(milliseconds) {
  var start = new Date().getTime();
  for (var i = 0; i < 1e7; i++) {
    if ((new Date().getTime() - start) > milliseconds){
      break;
    }
  }
}