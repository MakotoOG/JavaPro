import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Ren23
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
            System.out.println("英小文字の文字を入力してください。");
            String inp_ch = br.readLine();

            // 入力された文字の先頭部分を取得
            char[] c = inp_ch.toCharArray();

            // MyCharクラスのインスタンスの生成
            char ch = c[0];
            MyChar mychar = new MyChar(ch);

            // データの表示
            System.out.println("入力された英小文字：" + mychar.getChar());
            System.out.println("\n");

        }
        catch (IOException e)
        {
            System.out.println("入出力例外エラーです。");
        }
        catch (Exception e)
        {
            System.out.println("システム例外エラーです。");
        }
    }
}

