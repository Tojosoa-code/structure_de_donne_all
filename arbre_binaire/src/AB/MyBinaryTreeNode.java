package AB;

public class MyBinaryTreeNode<T> {
    public T data;
    public MyBinaryTreeNode<T> left;
    public MyBinaryTreeNode<T> right;

    public MyBinaryTreeNode(T data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}