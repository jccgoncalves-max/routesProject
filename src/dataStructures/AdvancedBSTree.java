package dataStructures;
/**
 * Advanced Binary Search Tree
 * @author AED  Team
 * @version 1.0
 * @param <K> Generic Key
 * @param <V> Generic Value
 */
abstract class AdvancedBSTree <K extends Comparable<K>,V> extends BSTree<K,V> {
    /**
     * Constructor
     */
    public AdvancedBSTree(){
        super();
    }
    public AdvancedBSTree(Comparator<K> compare){
        super(compare);
    }
    /**
     * Performs a single left rotation rooted at z node.
     * Node y was a  right  child  of z before the  rotation,
     * then z becomes the left child of y after the rotation.
     *         z=a
     *        /  \
     *       t1  y=b
     *          /  \
     *         t2 x=c
     *           /  \
     *          t3  t4
     * @param z - root of the rotation
     * @pre: z has a right child
     */
    void rotateLeft( BTNode<Entry<K,V>> z){
        BTNode<Entry<K,V>> y = (BTNode<Entry<K, V>>) z.getRightChild();
        BTNode<Entry<K,V>> t2 = (BTNode<Entry<K, V>>) y.getLeftChild();
        BTNode<Entry<K,V>> parent = (BTNode<Entry<K, V>>) z.getParent();

        if(parent== null)
            root = z;
        else if (parent.getLeftChild()==z) {
            parent.setLeftChild(y);
        }else{
            parent.setRightChild(y);
        }

        z.setRightChild(t2);
        if(t2!=null)
            t2.setParent(z);

        y.setLeftChild(z);
        z.setParent(y);

    }

    /**
     * Performs a single right rotation rooted at z node.
     * Node y was a left  child  of z before the  rotation,
     * then z becomes the right child of y after the rotation.
     * *          z=c
     *           /  \
     *        y=b  t4
     *        /  \
     *     x=a  t3
     *     /  \
     *   t1  t2
     * @param z - root of the rotation
     * @pre: z has a left child
     */
    void rotateRight( BTNode<Entry<K,V>> z){
        BTNode<Entry<K,V>> y = (BTNode<Entry<K,V>>) z.getLeftChild();
        BTNode<Entry<K,V>> t3 = (BTNode<Entry<K,V>>) y.getRightChild();
        BTNode<Entry<K,V>> parent = (BTNode<Entry<K,V>>) z.getParent();

        if(parent == null)
            root = z;
        else if (parent.getRightChild()== z) {
            parent.setRightChild(y);
        }else{
            parent.setLeftChild(y);
        }

        z.setLeftChild(t3);
        if(t3!= null)
            t3.setParent(z);

        y.setRightChild(z);
        z.setParent(y);

    }

    /**
     * Performs a tri-node restructuring (a single or double rotation).
     * Assumes the nodes are in one of following configurations:
     * <pre>
     *          z=c       z=c        z=a         z=a
     *          /  \      /  \       /  \        /  \
     *        y=b  t4   y=a  t4    t1  y=c     t1  y=b
     *       /  \      /  \           /  \         /  \
     *     x=a  t3    t1 x=b        x=b  t4       t2 x=c
     *    /  \          /  \       /  \             /  \
     *   t1  t2        t2  t3     t2  t3           t3  t4
     * </pre>
     * @return the new root of the restructured subtree
     */
    BTNode<Entry<K,V>> restructure (BTNode<Entry<K,V>> x) {
        BTNode<Entry<K,V>> y = (BTNode<Entry<K,V>>) x.getParent();
        BTNode<Entry<K,V>> z = (BTNode<Entry<K,V>>) y.getParent();

        if(z.getLeftChild()==y) {
            if (y.getLeftChild() == x) {
                rotateLeft(z);
                return y;
            } else {
                rotateLeft(z);
                rotateRight(y);
                return x;
            }
        }
        else{
            if(y.getRightChild()==x){
                rotateRight(z);
                return y;
            }else{
                rotateRight(y);
                rotateLeft(z);
                return x;
            }
        }

    }

}
