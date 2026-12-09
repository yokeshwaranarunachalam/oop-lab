package expt9;
import java.util.*;
class Node<T> {
  T data;
  Node<T> left, right;

  Node(T data) {
      this.data = data;
  }
}

public class Main {
  static <T> void preorder(Node<T> n) {
      if (n == null) return;
      System.out.print(n.data + " ");
      preorder(n.left);
      preorder(n.right);
  }

  static <T> void inorder(Node<T> n) {
      if (n == null) return;
      inorder(n.left);
      System.out.print(n.data + " ");
      inorder(n.right);
  }

  static <T> void postorder(Node<T> n) {
      if (n == null) return;
      postorder(n.left);
      postorder(n.right);
      System.out.print(n.data + " ");
  }

  static <T> void bfs(Node<T> n) {
      if (n == null) {
          System.out.println("Tree is empty");
          return;
      }

      Queue<Node<T>> q = new LinkedList<>();
      q.add(n);

      while (!q.isEmpty()) {
          Node<T> cur = q.remove();
          System.out.print(cur.data + " ");
          if (cur.left != null) q.add(cur.left);
          if (cur.right != null) q.add(cur.right);
      }
  }

  public static void main(String[] args) {
	  Node<Integer> root = new Node<>(1);
	  root.left = new Node<>(2);
	  root.right = new Node<>(3);
	  root.left.left = new Node<>(4);
	  root.left.right = new Node<>(5);
	  root.right.left = new Node<>(6);
	  root.right.right = new Node<>(7);

      /*System.out.print("Preorder: ");
      preorder(root);*/
	  
      /*System.out.print("Inorder: ");
      inorder(root);
      System.out.print("\nBFS: ");
      inorder(root);*/

      /*System.out.print("\nPostorder: ");
      postorder(root);*/

      System.out.print("Level Order: ");
      bfs(root);
      System.out.println("****************");
      System.out.println("YOKESHWARAN A");
      System.out.println("2117250020528");
      System.out.println("****************"); 
  }
}
