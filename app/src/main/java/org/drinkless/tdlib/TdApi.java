package org.drinkless.tdlib;

public class TdApi {
    public static class GetAuthorizationState extends Request {
        public static final int CONSTRUCTOR = 0x10000001;
        @Override
        public int getConstructor() { return CONSTRUCTOR; }
    }
    
    public static class AuthorizationStateWaitPhoneNumber extends AuthorizationState {
        public static final int CONSTRUCTOR = 0x10000002;
        @Override
        public int getConstructor() { return CONSTRUCTOR; }
    }
    
    public static abstract class Request {
        public abstract int getConstructor();
    }
    
    public static abstract class AuthorizationState extends Object {
        public abstract int getConstructor();
    }
    
    public static abstract class Object {
        public abstract int getConstructor();
    }
}
