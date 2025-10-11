package jp.go.test.testapi.exception;

import jp.go.test.testapi.dto.AppUserDto;

import java.util.List;

public class MessageListUser {

    private boolean success;
    private String message;
    private List<AppUserDto> data;

    public MessageListUser(boolean success, String message, List<AppUserDto> data) {
        this.success = success;
        this.message = message;
        this.data = data;
    }

    public MessageListUser() {
    }

    public boolean isSuccess() {
        return success;
    }

    public void setSuccess(boolean success) {
        this.success = success;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public List<AppUserDto> getData() {
        return data;
    }

    public void setData(List<AppUserDto> data) {
        this.data = data;
    }
}
