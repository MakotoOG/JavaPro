//
// 自作例外クラスの作成
//
public class MyNumberException extends Exception
{
    // コンストラクタの定義
    public MyNumberException(String mes)
    {
        // スーパークラスの呼び出し
        super(mes);
    }
}
