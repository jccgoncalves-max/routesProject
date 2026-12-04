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
        //TODO: Left as an exercise.

        tri<K,V> triple = find(key);

        if (triple.node() != null){
            V oldValue = triple.node().getElement().value();
            triple.node().setElement(new Entry<>(key, value));
            return oldValue;
        }
        AVLNode<Entry<K, V>> newNode = new AVLNode<>(new Entry<>(key, value), (AVLNode<Entry<K, V>>) triple.parent());

        if (triple.parent() == null){
            root = newNode;
        }else {

            if (triple.cmp() < 0)
                triple.parent().setLeftChild(newNode);
            else
                triple.parent().setRightChild(newNode);
        }
        currentSize++;
// --- AQUI ENTRA A VERIFICAÇÃO DE BALANCEAMENTO (SLIDE DA PROF) ---
        AVLNode<Entry<K, V>> atual = (AVLNode<Entry<K, V>>) newNode.getParent();

        while (atual != null) {
            int alturaAntiga = atual.getHeight();
            atual.updateHeight();

            if (!atual.isBalanced()) {
                AVLNode<Entry<K, V>> y = (AVLNode<Entry<K, V>>) atual.tallerChild();
                AVLNode<Entry<K, V>> x = (AVLNode<Entry<K, V>>) y.tallerChild();

                atual = (AVLNode<Entry<K, V>>) restructure(x);

                if (atual.getLeftChild() != null) {
                    ((AVLNode<Entry<K, V>>) atual.getLeftChild()).updateHeight();
                }
                if (atual.getRightChild() != null) {
                    ((AVLNode<Entry<K, V>>) atual.getRightChild()).updateHeight();
                }
                atual.updateHeight();
            }

            if (atual.getHeight() == alturaAntiga) {
                break;
            }

            atual = (AVLNode<Entry<K, V>>) atual.getParent();
        }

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
        //TODO: Left as an exercise.
        return null;
    }

    /**
     * Rebalance method called by insert and remove.  Traverses the path from
     * zPos to the root. For each node encountered, we recompute its height
     * and perform a trinode restructuring "restructure" if it's unbalanced.
     * the rebalance is completed with O(log n)running time
     */
    void rebalance(AVLNode<Entry<K,V>> zPos) {
        //TODO: Left as an exercise.
    }
    
    private void invariant(){
        assert isAVL(): " AVL tree";
    }

    private boolean isAVL() {
        if (isEmpty() || size()==1)
            return true;
        return isAVL((AVLNode<Entry<K,V>>)root);
    }

    private boolean isAVL(AVLNode<Entry<K,V>> node) {
        //TODO: Left as an exercise.
    return false;
    }

}
