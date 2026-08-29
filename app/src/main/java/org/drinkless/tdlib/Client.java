package org.drinkless.tdlib;

public class Client {
    public interface ResultHandler {
        void onResult(TdApi.Object object);
    }
    
    public interface ExceptionHandler {
        void onException(Exception exception);
    }
    
    public interface UpdateHandler {
        void onResult(TdApi.Object object);
    }
    
    public static Client create(UpdateHandler updateHandler, ExceptionHandler exceptionHandler, Object parameter) {
        return new Client();
    }
    
    public void send(TdApi.Request request, ResultHandler resultHandler) {
        if (request instanceof TdApi.GetAuthorizationState) {
            resultHandler.onResult(new TdApi.AuthorizationStateWaitPhoneNumber());
        }
    }
    
    public void execute(TdApi.Request request) {
    }
}
