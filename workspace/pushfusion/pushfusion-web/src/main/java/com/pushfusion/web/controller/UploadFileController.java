package com.pushfusion.web.controller;


import java.util.Iterator;



import org.apache.commons.codec.binary.Base64;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.MultipartHttpServletRequest;

  
@Controller
public class UploadFileController {

	@PreAuthorize("hasRole('UPLOAD_FILES')")
	@RequestMapping(value = "/apps/upload", method = RequestMethod.POST)
	@ResponseBody
	public String uploadLogo(MultipartHttpServletRequest request) {
		final Logger logger = LoggerFactory.getLogger(UploadFileController.class);
		logger.debug("entered UploadFileController");
		try {
			Iterator<String> itr = request.getFileNames();
			MultipartFile multipartFile = request.getFile(itr.next());
			logger.debug("multipart: " + multipartFile.getName());
			//String type = multipartFile.getContentType();
			//System.out.println(type);
			if (multipartFile.getBytes().length > 0 /*&& (type == "image/jpeg" || type == "image/png" || type == "image/gif" || type == "application/octet-stream")*/) {   
				String file = new String(Base64.encodeBase64(multipartFile.getBytes()));
				logger.debug("File String: " + file);
				return file;
			}   
		} catch (Exception e) {
			logger.debug("didnt get multipart");
		}
		return null;
	}
}