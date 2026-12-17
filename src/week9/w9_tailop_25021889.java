package week9;

import java.util.ArrayList;
import java.util.List;
public class w9_tailop_25021889 {

    public static class TreeNode<T> {
        T data;
        TreeNode<T> parent;
        TreeNode<T> firstChild;
        TreeNode<T> nextSibling;

        public TreeNode(T data) {
            this.data = data;
            this.parent = null;
            this.firstChild = null;
            this.nextSibling = null;
        }

        @Override
        public String toString() {
            return String.valueOf(data);
        }
    }

    private TreeNode<Object> root;

    public w9_tailop_25021889() {
        this.root = null;
    }

    public TreeNode<Object> getRoot() {
        return root;
    }

    public void setRoot(TreeNode<Object> root) {
        this.root = root;
    }

    public TreeNode<Object> getFirstChild(TreeNode<Object> node) {
        if (node == null) return null;
        return node.firstChild;
    }

    public TreeNode<Object> getNextSibling(TreeNode<Object> node) {
        if (node == null) return null;
        return node.nextSibling;
    }

    public TreeNode<Object> getParent(TreeNode<Object> node) {
        if (node == null) return null;
        return node.parent;
    }

    public TreeNode<Object> addChild(TreeNode<Object> parentNode, Object data) {
        TreeNode<Object> newNode = new TreeNode<>(data);
        newNode.parent = parentNode;

        if (parentNode == null) {
            if (this.root == null) {
                this.root = newNode;
            }
            return newNode;
        }

        if (parentNode.firstChild == null) {
            parentNode.firstChild = newNode;
        } else {
            TreeNode<Object> current = parentNode.firstChild;
            while (current.nextSibling != null) {
                current = current.nextSibling;
            }
            current.nextSibling = newNode;
        }

        return newNode;
    }

    public List<TreeNode<Object>> getChildren(TreeNode<Object> node) {
        List<TreeNode<Object>> children = new ArrayList<>();
        if (node == null) return children;

        TreeNode<Object> current = node.firstChild;
        while (current != null) {
            children.add(current);
            current = current.nextSibling;
        }
        return children;
    }

    public static void main(String[] args) {
        w9_tailop_25021889 tree = new w9_tailop_25021889();

        TreeNode<Object> rootA = tree.addChild(null, "A");
        TreeNode<Object> nodeB = tree.addChild(rootA, "B");
        TreeNode<Object> nodeC = tree.addChild(rootA, "C");
        TreeNode<Object> nodeD = tree.addChild(rootA, "D");

        TreeNode<Object> nodeE = tree.addChild(nodeB, "E");
        TreeNode<Object> nodeF = tree.addChild(nodeB, "F");

        TreeNode<Object> firstChildOfA = tree.getFirstChild(rootA);
        System.out.println("Con truong cua A: " + (firstChildOfA != null ? firstChildOfA.data : "Khong co"));

        TreeNode<Object> nextSiblingOfB = tree.getNextSibling(nodeB);
        System.out.println("Em lien ke cua B: " + (nextSiblingOfB != null ? nextSiblingOfB.data : "Khong co"));

        TreeNode<Object> parentOfE = tree.getParent(nodeE);
        System.out.println("Bo cua E: " + (parentOfE != null ? parentOfE.data : "Khong co"));

        System.out.println("Em lien ke cua D: " + tree.getNextSibling(nodeD));
        System.out.println("Bo cua Root (A): " + tree.getParent(rootA));
    }
}