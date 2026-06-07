public class MyNumber
{
    // クラス変数の宣言
    private int num;

    // コンストラクタの定義
    public MyNumber(int num)
    {
        try
        {
            // 例外が発生する可能性のあるコード

            // 入力数字が範囲外の時は例外スローを行う
            if (num < 0 || num >1000)
            {
                // 例外エラー出力メッセージ
                String mes = "入力数字が範囲外です。0から1000の数字を入力してください。";
                // 例外クラスのインスタンスの生成
                MyNumberException e = new MyNumberException(mes);
                // 例外をスローする
                throw e;
            }
            else
            {
                this.num = num;
            }
        }
        catch (MyNumberException e)
        {
            // 例外処理
            System.out.println(e.getMessage());
        }
    }

    // 数字の設定を行う
    public void setNumber(int num)
    {
        try
        {
            // 例外が発生する可能性のあるコード

            // 入力数字が範囲外の時は例外スローを行う
            if (num < 0 || num >1000)
            {
                // 例外エラー出力メッセージ
                String mes = "入力数字が範囲外です。0から1000の数字を入力してください。";
                // 例外クラスのインスタンスの生成
                MyNumberException e = new MyNumberException(mes);
                // 例外をスローする
                throw e;
            }
            else
            {
                this.num = num;
            }
        }
        catch (MyNumberException e)
        {
            // 例外処理
            System.out.println(e.getMessage());
        }
    }

    // 数字の取得を行う
    public int getNumber()
    {
        return num;
    }

}

