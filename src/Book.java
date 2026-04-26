public class Book {

    // Book ID、书名、作者、是否借出、借阅人
    private int id;
    private String title;
    private String author;
    private boolean isBorrowed;
    private String borrower;

    // 构造方法
    public Book(int id, String title, String author){
        this.id = id;
        this.title = title;
        this.author = author;
        // 默认未借出
        this.isBorrowed = false;
        // 默认无借阅人
        this.borrower = null;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public boolean isBorrowed() {
        return isBorrowed;
    }

    public void setBorrowed(boolean borrowed) {
        isBorrowed = borrowed;
    }

    public String getBorrower() {
        return borrower;
    }

    public void setBorrower(String borrower) {
        this.borrower = borrower;
    }

    // 重写 toString 方法
    public String toString(){
        /* 三元运算符：结果 = (条件) ? 表达式1 : 表达式2;  
         * 如果条件为 true，返回表达式1的值
         * 如果条件为 false，返回表达式2的值
        */
        String status = isBorrowed ? "借出中（借阅人：" + borrower + "）" : "可借阅";
        return String.format("%-6d %-20s %-15s %s\n", id, title, author, status);
    }

}
