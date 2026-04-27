package com.api.validation;

import org.springframework.stereotype.Service;
import jakarta.servlet.http.HttpServletRequest;

@Service
public class RequestValidationService {
	
  public boolean isValid(HttpServletRequest req) {
	  String clientId = req.getHeader("X-Client-Id");
	  if(clientId == null || clientId.isEmpty()) {
		  return false;
	  }
	  else {
		  return true;
	  }
  }

}
