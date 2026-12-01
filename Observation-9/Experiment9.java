package observation;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

class BinaryTree<T> {

    class Node {
        T value;
        Node leftChild, rightChild;

        Node(T value) {
            this.value = value;
        }
    }

    Node root;

    Node buildNode(T value) {
        return new Node(value);
    }

    void traversePreorder(Node currentNode) {
        if (currentNode == null) return;
        System.out.print(currentNode.value + " ");
        traversePreorder(currentNode.leftChild);
        traversePreorder(currentNode.rightChild);
    }

    void traverseInorder(Node currentNode) {
        if (currentNode == null) return;
        traverseInorder(currentNode.leftChild);
        System.out.print(currentNode.value + " ");
        traverseInorder(currentNode.rightChild);
    }

    void traversePostorder(Node currentNode) {
        if (currentNode == null) return;
        traversePostorder(currentNode.leftChild);
        traversePostorder(currentNode.rightChild);
        System.out.print(currentNode.value + " ");
    }

    void traverseLevelOrder(Node currentNode) {
        if (currentNode == null) return;

        Queue<Node> pendingNodes = new LinkedList<>();
        pendingNodes.add(currentNode);

        while (!pendingNodes.isEmpty()) {
            Node node = pendingNodes.remove();
            System.out.print(node.value + " ");

            if (node.leftChild != null)
                pendingNodes.add(node.leftChild);

            if (node.rightChild != null)
                pendingNodes.add(node.rightChild);
        }
    }

    void showTraversals() {
        if (root == null) {
            System.out.println("Tree is empty");
            return;
        }

        System.out.print("Preorder = ");
        traversePreorder(root);
        System.out.println();

        System.out.print("Inorder = ");
        traverseInorder(root);
        System.out.println();

        System.out.print("Postorder = ");
        traversePostorder(root);
        System.out.println();

        System.out.print("Level Order = ");
        traverseLevelOrder(root);
        System.out.println();
    }
}

public class obs9 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("BINARY TREE TEST CASES");
        System.out.println("1. Normal Tree");
        System.out.println("2. Breadth-First Search");
        System.out.println("3. Multi-Level Tree");
        System.out.println("4. Single Node Tree");
        System.out.println("5. Left-Skewed Tree");
        System.out.println("6. Right-Skewed Tree");
        System.out.println("7. Empty Tree");
        System.out.println("8. String Tree");
        System.out.println("9. Character Tree");
        System.out.println("10. Full 7-Node Tree");

        System.out.print("Enter test case number: ");
        int testCase = input.nextInt();

        switch (testCase) {

            case 1: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter left node: ");
                int leftValue = input.nextInt();

                System.out.print("Enter right node: ");
                int rightValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);

                System.out.println("Normal Tree");
                System.out.print("Preorder = ");
                tree.traversePreorder(tree.root);
                System.out.println();
                break;
            }

            case 2: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter left node: ");
                int leftValue = input.nextInt();

                System.out.print("Enter right node: ");
                int rightValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);

                System.out.println("Breadth-First Search");
                System.out.print("Level Order = ");
                tree.traverseLevelOrder(tree.root);
                System.out.println();
                break;
            }

            case 3: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter left node: ");
                int leftValue = input.nextInt();

                System.out.print("Enter right node: ");
                int rightValue = input.nextInt();

                System.out.print("Enter left-left node: ");
                int leftLeftValue = input.nextInt();

                System.out.print("Enter left-right node: ");
                int leftRightValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);
                tree.root.leftChild.leftChild = tree.buildNode(leftLeftValue);
                tree.root.leftChild.rightChild = tree.buildNode(leftRightValue);

                System.out.println("Multi-Level Tree");
                tree.showTraversals();
                break;
            }

            case 4: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);

                System.out.println("Single Node Tree");
                tree.showTraversals();
                break;
            }

            case 5: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter left node: ");
                int leftValue = input.nextInt();

                System.out.print("Enter left-left node: ");
                int leftLeftValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.leftChild.leftChild = tree.buildNode(leftLeftValue);

                System.out.println("Left-Skewed Tree");
                tree.showTraversals();
                break;
            }

            case 6: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter right node: ");
                int rightValue = input.nextInt();

                System.out.print("Enter right-right node: ");
                int rightRightValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.rightChild = tree.buildNode(rightValue);
                tree.root.rightChild.rightChild = tree.buildNode(rightRightValue);

                System.out.println("Right-Skewed Tree");
                tree.showTraversals();
                break;
            }

            case 7: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.println("Empty Tree");
                tree.showTraversals();
                break;
            }

            case 8: {
                BinaryTree<String> tree = new BinaryTree<>();

                System.out.print("Enter root string: ");
                String rootValue = input.next();

                System.out.print("Enter left string: ");
                String leftValue = input.next();

                System.out.print("Enter right string: ");
                String rightValue = input.next();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);

                System.out.println("String Tree");
                tree.showTraversals();
                break;
            }

            case 9: {
                BinaryTree<Character> tree = new BinaryTree<>();

                System.out.print("Enter root character: ");
                char rootValue = input.next().charAt(0);

                System.out.print("Enter left character: ");
                char leftValue = input.next().charAt(0);

                System.out.print("Enter right character: ");
                char rightValue = input.next().charAt(0);

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);

                System.out.println("Character Tree");
                tree.showTraversals();
                break;
            }

            case 10: {
                BinaryTree<Integer> tree = new BinaryTree<>();

                System.out.print("Enter root: ");
                int rootValue = input.nextInt();

                System.out.print("Enter left node: ");
                int leftValue = input.nextInt();

                System.out.print("Enter right node: ");
                int rightValue = input.nextInt();

                System.out.print("Enter left-left node: ");
                int leftLeftValue = input.nextInt();

                System.out.print("Enter left-right node: ");
                int leftRightValue = input.nextInt();

                System.out.print("Enter right-left node: ");
                int rightLeftValue = input.nextInt();

                System.out.print("Enter right-right node: ");
                int rightRightValue = input.nextInt();

                tree.root = tree.buildNode(rootValue);
                tree.root.leftChild = tree.buildNode(leftValue);
                tree.root.rightChild = tree.buildNode(rightValue);
                tree.root.leftChild.leftChild = tree.buildNode(leftLeftValue);
                tree.root.leftChild.rightChild = tree.buildNode(leftRightValue);
                tree.root.rightChild.leftChild = tree.buildNode(rightLeftValue);
                tree.root.rightChild.rightChild = tree.buildNode(rightRightValue);

                System.out.println("Full 7-Node Tree");
                tree.showTraversals();
                break;
            }

            default:
                System.out.println("Invalid test case number");
        }
        System.out.println("================");  
        System.out.println("KAVINRAJA A R");         
        System.out.println("2117250020194");         
        System.out.println("================"); 


        input.close();
    }
}