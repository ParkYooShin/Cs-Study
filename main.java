import DesignParrten.singleTonExample;

public class main {
         // 사용
    singleTonExample a = singleTonExample.getInstance();
    singleTonExample b = singleTonExample.getInstance();
    System.out.println(a == b); // true → 같은 객체
}
