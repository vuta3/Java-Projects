import java.util.Random;

public class Main {
  public static void main(String[] args) {
    
    Random random = new Random();
    String[] fortunes = {
  "大吉","中吉","忠告","不穏","邪気","お前はそれでいいのか？","大凶（備えろ…そうすれば生き残れるかもな…）",
};
int result = random.nextInt(fortunes.length);
    
System.out.println("今日のあなたの運勢は...");
System.out.println(fortunes[result]);
    
  }
}
