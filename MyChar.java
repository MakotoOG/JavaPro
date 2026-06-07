public class MyChar
{
    // クラス変数の宣言
    private char ch;

    // コンストラクタの定義
    public MyChar(char ch)
    {
        try
        {
            // 例外が発生する可能性のあるコード

            // 英小文字の時は入力値を設定し、英小文字以外の入力値の時は例外をスローする
            if (ch >= 'a' && ch <= 'z')
            {
                this.ch = ch;
            }
            else
            {
                // 入力値にはスペースを設定する
                ch = ' ';
                // 例外エラー出力メッセージ
                String mes = "英小文字以外の文字が入力されています。";
                // 例外クラスのインスタンスの生成
                MyCharException e = new MyCharException(mes);
                // 例外をスローする
                throw e;
            }
        }
        catch (MyCharException e)
        {
            // 例外処理
            System.out.println(e.getMessage());
        }
    }

    // 英小文字の取得を行う
    public char getChar()
    {
        return ch;
    }

}

