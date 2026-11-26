package dataStructures;
/**
 * AVL Tree Sorted Map
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
public class AVLTree<K extends Comparable<K>,V> extends AdvancedBSTree<K,V>{
    /**
     * Constructor
     */
    public AVLTree(){
        super();
    }
    public AVLTree(Comparator<K> compare){
        super(compare);
    }
    /**
     * If exists an entry with this Key, update the node with new element
     * and return the old value of the entry
     * otherwise, insert the newNode, "rebalance"
     * from the insertion position and return value
     *
     * @param key
     * @param value
     * @return
     */
    public V put(K key, V value) {
        tri<K,V> triple = find(key);
        if(triple.node()!=null){
            V oldValue =  triple.node().getElement().value();
            triple.node().setElement(new Entry<>(key,value));
            return oldValue;
        }
        AVLNode<Entry<K,V>> newNode = new AVLNode<>(new Entry<>(key,value));
        if(triple.parent()==null){
            root = newNode;
        }else{
            newNode.setParent(root);
            if(triple.cmp()<0){
                triple.parent().setLeftChild(newNode);
            }else {
                triple.parent().setRightChild(newNode);
            }
        }
        currentSize++;

        if(triple.parent()!=null){
            rebalance((AVLNode<Entry<K,V>>) triple.parent());
        }
        invariant();
        return null;
    }

    /**
     * If does not exist a entry with this Key, return null
     * otherwise, remove the node where is the element with this key,
     * "rebalance" from the removal position and return value
     * @param key whose entry is to be removed from the map
     * @return
     */
    public V remove(K key) {
        tri<K, V> triple = find(key);
        if (triple.node() == null) {
            return null;
        }

        BTNode<Entry<K, V>> nodeToRemove = triple.node();
        V oldValue = nodeToRemove.getElement().value();

        if (nodeToRemove.getLeftChild() != null && nodeToRemove.getRightChild() != null) {
            BTNode<Entry<K, V>> successor = (BTNode<Entry<K, V>>) nodeToRemove.getRightChild();
            while (successor.getLeftChild() != null) {
                successor = (BTNode<Entry<K, V>>) successor.getLeftChild();
            }
            nodeToRemove.setElement(successor.getElement());
            nodeToRemove = successor;
        }


        BTNode<Entry<K, V>> child;
        if (nodeToRemove.getLeftChild() != null) {
            child = (BTNode<Entry<K, V>>) nodeToRemove.getLeftChild();
        } else {
            child = (BTNode<Entry<K, V>>) nodeToRemove.getRightChild();
        }

        BTNode<Entry<K, V>> parent = (BTNode<Entry<K, V>>) nodeToRemove.getParent();

        if (child != null) {
            child.setParent(parent);
        }

        if (parent == null) {
            root = child;
        } else if (parent.getLeftChild() == nodeToRemove) {
            parent.setLeftChild(child);
        } else {
            parent.setRightChild(child);
        }

        currentSize--;

        if (parent != null) {
            rebalance((AVLNode<Entry<K, V>>) parent);
        }

        invariant();
        return oldValue;
    }


    /**
     * Rebalance method called by insert and remove. Traverses the path from
     * zPos to the root. For each node encountered, we recompute its height
     * and perform a trinode restructuring "restructure" if it's unbalanced.
     * the rebalance is completed with O(log n) running time
     */
    void rebalance(AVLNode<Entry<K, V>> zPos) {
        AVLNode<Entry<K, V>> current = zPos;

        while (current != null ) {
            int oldHeight = current.getHeight();
            recomputeHeight(current);

            int balanceFactor = Math.abs(height(current.getLeftChild()) - height(current.getRightChild()));

            if (balanceFactor > 1) {
                AVLNode<Entry<K, V>> y = tallerChild(current);
                AVLNode<Entry<K, V>> x = tallerChild(y);

                current = (AVLNode<Entry<K, V>>) restructure(x);

                recomputeHeight((AVLNode<Entry<K, V>>) current.getLeftChild());
                recomputeHeight((AVLNode<Entry<K, V>>) current.getRightChild());
                recomputeHeight(current);
            }

            if (current.getHeight() == oldHeight) {
                break;// O break sai do ciclo e o return sai da funçã.
            }

            current = (AVLNode<Entry<K, V>>) current.getParent();
        }
    }

    private void recomputeHeight(AVLNode<Entry<K, V>> node) {
        if (node != null) {
            node.setHeight(1 + Math.max(height(node.getLeftChild()), height(node.getRightChild())));
        }
    }

    private int height(Node<Entry<K, V>> node) {
        if (node == null) {
            return -1;
        }
        return ((AVLNode<Entry<K, V>>) node).getHeight();
    }

    private AVLNode<Entry<K, V>> tallerChild(AVLNode<Entry<K, V>> node) {
        int leftHeight = height(node.getLeftChild());
        int rightHeight = height(node.getRightChild());

        if (leftHeight > rightHeight) {
            return (AVLNode<Entry<K, V>>) node.getLeftChild();
        }
        if (rightHeight > leftHeight) {
            return (AVLNode<Entry<K, V>>) node.getRightChild();
        }

        BTNode<Entry<K, V>> parent = (BTNode<Entry<K, V>>) node.getParent();
        if (parent != null && parent.getLeftChild() == node) {
            return (AVLNode<Entry<K, V>>) node.getLeftChild();
        }
        return (AVLNode<Entry<K, V>>) node.getRightChild();
    }


    private void invariant(){
        assert isAVL(): " AVL tree";
    }

    private boolean isAVL() {
        if (isEmpty() || size()==1)
            return true;
        return isAVL((AVLNode<Entry<K,V>>)root);
    }


    private boolean isAVL(AVLNode<Entry<K, V>> node) {
        return isAVL(node, null, null);
    }

    private boolean isAVL(AVLNode<Entry<K, V>> node, K min, K max) {
        if (node == null) {
            return true;
        }

        K key = node.getElement().key();
        if ((min != null && key.compareTo(min) <= 0) || (max != null && key.compareTo(max) >= 0)) {
            return false;
        }

        AVLNode<Entry<K, V>> left = (AVLNode<Entry<K, V>>) node.getLeftChild();
        AVLNode<Entry<K, V>> right = (AVLNode<Entry<K, V>>) node.getRightChild();

        int leftHeight = height(left);
        int rightHeight = height(right);

        if (node.getHeight() != 1 + Math.max(leftHeight, rightHeight)) {
            return false;
        }

        if (Math.abs(leftHeight - rightHeight) > 1) {
            return false;
        }

        return isAVL(left, min, key) && isAVL(right, key, max);
    }

}
