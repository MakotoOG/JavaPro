import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class Rensyu21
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

    // メインメソッド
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
            System.out.println("書籍の個数を入力してください。");
            String num_str = br.readLine();
            int num = Integer.parseInt(num_str);

            // Bookクラスのインスタンスの生成
            Book[] book = new Book[num];

            // データの入力
            for (int i = 0; i < num; i++)
            {
                // ISBNコードの入力
                System.out.println("ISBNコードを入力してください。");
                String isbn = br.readLine();

                // タイトルの入力
                System.out.println("タイトルを入力してください。");
                String title = br.readLine();

                book[i] = new Book(isbn, title);
            }

            // データの表示
            System.out.println("＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊");
            System.out.println("　　書籍データ一覧表示　　　　");
            System.out.println("＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊");
            System.out.println("\n");

            for (int j = 0; j < num; j++)
            {
                System.out.println("ISBNコード：" + book[j].getIsbn());
                System.out.println("タイトル：" + book[j].getTitle());
                System.out.println("\n");
            }

            // データの変更

            // 変更するデータ番号の入力
            System.out.println("変更するデータ番号を入力してください。( 0 から " + (num - 1) + " )");
            String upd_num_str = br.readLine();
            int upd_num = Integer.parseInt(upd_num_str);

            // 変更するタイトルの入力
            System.out.println("タイトルを入力してください。");
            String title2 = br.readLine();

            // タイトルを変更する
            book[upd_num].setTitle(title2);


            // データの再表示

            System.out.println("＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊");
            System.out.println("　　書籍データ一覧表示（変更）　　　　");
            System.out.println("＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊＊");
            System.out.println("\n");

            for (int k = 0; k < num; k++)
            {
                System.out.println("ISBNコード：" + book[k].getIsbn());
                System.out.println("タイトル：" + book[k].getTitle());
                System.out.println("\n");
            }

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
