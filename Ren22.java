import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Ren22
{
    // 実行環境に応じて使う Charset を決めるメソッド
    private static Charset decideCharset()
    {
        // OS名の取得
        String osName = System.getProperty("os.name").toLowerCase();

        // 簡易判定: windows 系なら MS932、それ以外は UTF-8
        if (osName.contains("win"))
        {
            return Charset.forName("MS932");
        }
        else
        {
            return StandardCharsets.UTF_8;
        }
    }

    public static void main(String[] args)
    {
        try
        {
            // 文字コードの設定
            //Charset charset = Charset.forName("MS932");   // Windowsの場合
         	//Charset charset = Charset.forName("UTF-8"); // Linuxの場合
            Charset charset = decideCharset();

            // InputStreamReaderクラスのインスタンスの生成
            InputStreamReader isr = new InputStreamReader(System.in, charset);
            // BufferedReaderクラスのインスタンスの生成
            BufferedReader br = new BufferedReader(isr);

            // 個数の入力
            System.out.println("0から1000までの数字を入力してください。");
            String num_str = br.readLine();
            int num = Integer.parseInt(num_str);

            // MyNumberクラスのインスタンスの生成
            MyNumber number = new MyNumber(num);

            // データの表示
            System.out.println("入力された数字：" + number.getNumber());
            System.out.println("\n");

        }
        catch (IOException e)
        {
            System.out.println("入出力例外エラーです。");
        }
        catch (NumberFormatException e)
        {
            System.out.println("数値の入力値が不正な値です。");
        }
        catch (Exception e)
        {
            System.out.println("システム例外エラーです。");
        }
    }
}

