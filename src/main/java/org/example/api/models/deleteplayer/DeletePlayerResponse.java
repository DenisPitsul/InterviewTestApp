package org.example.api.models.deleteplayer;

public class DeletePlayerResponse {
    private Object body;
    private String statusCode;
    private int statusCodeValue;

    public DeletePlayerResponse(Object body, String statusCode, int statusCodeValue) {
        this.body = body;
        this.statusCode = statusCode;
        this.statusCodeValue = statusCodeValue;
    }

    public DeletePlayerResponse() {}

    public Object getBody() {
        return body;
    }

    public void setBody(Object body) {
        this.body = body;
    }

    public String getStatusCode() {
        return statusCode;
    }

    public void setStatusCode(String statusCode) {
        this.statusCode = statusCode;
    }

    public int getStatusCodeValue() {
        return statusCodeValue;
    }

    public void setStatusCodeValue(int statusCodeValue) {
        this.statusCodeValue = statusCodeValue;
    }
}
