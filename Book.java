//
// Book.java : Bookクラスの作成
//
public class Book
{
    // クラス変数の定義
    private String isbn;        // ISBNコード
    private String title;       // タイトル

    // コンストラクタの定義
    public Book(String isbn, String title)
    {
        this.isbn  = isbn;
        this.title = title;
    }

    // タイトルの設定メソッド
    public void setTitle(String title)
    {
        this.title = title;
    }

    // ISBコードの取得メソッド
    public String getIsbn()
    {
        return isbn;
    }

    // タイトルの取得メソッド
    public String getTitle()
    {
        return title;
    }

}
