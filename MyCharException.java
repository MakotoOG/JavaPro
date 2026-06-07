//
// 自作例外クラスの作成
//
public class MyCharException extends Exception
{
    // コンストラクタの定義
    public MyCharException(String mes)
    {
        // スーパークラスの呼び出し
        super(mes);
    }
}
