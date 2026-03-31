package com.ybl.ypp.shared.exceptions;

import org.zalando.problem.AbstractThrowableProblem;
import org.zalando.problem.Status;

import java.net.URI;
import java.util.Map;

public abstract class AbstractYPPBusinessException extends AbstractThrowableProblem {

		public AbstractYPPBusinessException(URI type, String defaultMessage, Status status, 
                String entityName, String errorKey, String casuse,Map<String, Object> alertParameters)
		{
			super(type, defaultMessage, Status.BAD_REQUEST, null, null, null,alertParameters);			
		}		
}
