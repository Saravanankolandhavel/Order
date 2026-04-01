
package com.processing.service;

import java.util.Map;

public interface ProcessingService {
         String processRequest(Object request, Map<String, Object> headers, String uniqueId);
}