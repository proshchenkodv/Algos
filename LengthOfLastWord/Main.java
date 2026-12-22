import java.io.IOException;

public class Main {
    static void main(String[] args) throws IOException {
        String data = new String(System.in.readAllBytes(), java.nio.charset.StandardCharsets.UTF_8);
        int length = data.length()-1;
        int result = 0;
        while (data.charAt(length) == ' ') {
            length--;
        }
        for(;length>0  && data.charAt(length) != ' ';length--){
            result++;
        }
        System.out.println(result);
    }
}