package hc.service;

/** One token sequence for the whole centre. Static because the sequence belongs to the class, not a patient. */
public class TokenService {
    private static int next = 1;
    private TokenService() { }
    public static synchronized int nextToken() { return next++; }
    public static synchronized void reset()    { next = 1; }
}
