
public class ContactTree {
    private TreeNode root;
    private int visitedCount;
    public boolean insert(Contact contact) {
        if (contact == null) {
            return false;
        }
        int sizeBefore = size();
        root = insertRecursive(root, contact);
        return size() > sizeBefore;
    }
    private TreeNode insertRecursive(TreeNode currentNode, Contact contact) {
        if (currentNode==null)return new TreeNode(contact);

        int comparison = contact.getName().compareTo(currentNode.contact.getName());
        if (comparison < 0) {
            currentNode.left = insertRecursive(currentNode.left, contact);
        }
        else if (comparison > 0) {
            currentNode.right = insertRecursive(currentNode.right, contact);
        }
        return currentNode;
    }
    public Contact find(String name){
        if (name==null){
            System.out.println("Bakılan düğüm sayısı 0");
            return null;
        }
        visitedCount = 0;
        Contact foundContact = findRecursive(root, name);
        System.out.println("Bakılan Düğüm sayısı = ("+ name +"): " + visitedCount);
        return foundContact;
    }
    private Contact findRecursive(TreeNode currentNode, String targetName) {
        if (currentNode==null) {
            return null;
        }
        visitedCount++;
        int comparison = targetName.compareTo(currentNode.contact.getName());
        if (comparison == 0) {
            return currentNode.contact;
        } else if (comparison < 0) {
            return findRecursive(currentNode.left, targetName);
        } else {
            return findRecursive(currentNode.right, targetName);
        }
    }
    public boolean delete(String name) {
        if (name == null) {
            return false;
        }
        int sizeBefore = size();
        root = deleteRecursive(root, name);
        return size() < sizeBefore;
    }
    private TreeNode deleteRecursive(TreeNode currentNode, String targetName) {
        if (currentNode == null) {
            return null;
        }

        int comparison = targetName.compareTo(currentNode.contact.getName());
        if (comparison < 0) {
            currentNode.left = deleteRecursive(currentNode.left, targetName);
        } else if (comparison > 0) {
            currentNode.right = deleteRecursive(currentNode.right, targetName);
        } else {
            if (currentNode.left == null) {
                return currentNode.right;
            }
            if (currentNode.right == null) {
                return currentNode.left;
            }

            TreeNode successorNode = findMinNode(currentNode.right);
            currentNode.contact = successorNode.contact;
            currentNode.right = deleteRecursive(currentNode.right, successorNode.contact.getName());
        }
        return currentNode;
    }
    private TreeNode findMinNode(TreeNode node) {
        TreeNode currentNode = node;
        while (currentNode.left != null) {
            currentNode = currentNode.left;
        }
        return currentNode;
    }
    public void printInOrder() {
        printInOrderRecursive(root);
    }
    private void printInOrderRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return;
        }
        printInOrderRecursive(currentNode.left);
        System.out.println(currentNode.contact);
        printInOrderRecursive(currentNode.right);
    }
    public void printPreOrder() {
        printPreOrderRecursive(root);
    }
    private void printPreOrderRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return;
        }
        System.out.println(currentNode.contact);
        printPreOrderRecursive(currentNode.left);
        printPreOrderRecursive(currentNode.right);
    }
    public int size() {
        return sizeRecursive(root);
    }
    private int sizeRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return 0;
        }
        return 1 + sizeRecursive(currentNode.left) + sizeRecursive(currentNode.right);
    }
    public int height() {
        return heightRecursive(root);
    }
    private int heightRecursive(TreeNode currentNode) {
        if (currentNode == null) {
            return -1;
        }
        int leftHeight = heightRecursive(currentNode.left);
        int rightHeight = heightRecursive(currentNode.right);
        return 1 + Math.max(leftHeight, rightHeight);
    }
    public void printByPrefix(String prefix) {
        if (prefix == null) {
            return;
        }
        printByPrefixRecursive(root, prefix);
    }
    private void printByPrefixRecursive(TreeNode currentNode, String prefix) {
        if (currentNode == null) {
            return;
        }
        printByPrefixRecursive(currentNode.left, prefix);
        if (currentNode.contact.getName().startsWith(prefix)) {
            System.out.println(currentNode.contact);
        }
        printByPrefixRecursive(currentNode.right, prefix);
    }

}
