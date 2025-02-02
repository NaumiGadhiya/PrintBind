package com.printbind.model.response;

import com.printbind.model.error.CustomError;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.util.Collection;
import java.util.Collections;

@Getter
@Setter
@NoArgsConstructor
public class GlobalResponse {

    private Object data;
    private String status;
    private Collection<CustomError> error = Collections.emptyList();
    private String message;

//    public GlobalResponse(Object data, Collection<CustomError> error) {
//        this.data = data;
//        this.error = error;
//        this.status = determineStatus(data, error);
//    }
//
//    public GlobalResponse(Object data, String status, Collection<CustomError> error) {
//        this.data = data;
//        this.status = status;
//        this.error = error;
//    }

    public GlobalResponse(Object data, Collection<CustomError> error, String message) {
        this.data = data;
        this.error = error;
        this.message = message;
        this.status = determineStatus(data, error);
    }

    private String determineStatus(Object data, Collection<CustomError> error) {
        if (error != null && !error.isEmpty()) {
            return "Error";
        } else if (data != null) {
            return "Success";
        } else {
            return "Unknown";
        }
    }
}
