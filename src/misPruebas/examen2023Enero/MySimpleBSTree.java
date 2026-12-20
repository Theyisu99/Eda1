package misPruebas.examen2023Enero;

import java.util.ArrayList;
import java.util.Iterator;

public class MySimpleBSTree<T extends Comparable<T>> implements Iterable<T> {
	private static class BSTNode<T> {
		private T nodeValue;
		private BSTNode<T> left, right;

		public BSTNode(T value) {
			nodeValue = value;
			left = null;
			right = null;
		}
	}

	private BSTNode<T> root;

	public MySimpleBSTree() {
		this.root = null;
	}

	public void clear() {
		clear(this.root);
		this.root = null;
	}

	private void clear(BSTNode<T> current) {
		if (current == null) return;
		clear(current.left);
		clear(current.right);
		current.left = null;
		current.right = null;
		current.nodeValue = null;
	}

	public boolean add(T item) {
		if (find(item) != null) return false;
		this.root = add(this.root, item);
		return true;
	}

	private BSTNode<T> add(BSTNode<T> current, T item) {
		if (current == null) return new BSTNode<>(item);
		int cmp = item.compareTo(current.nodeValue);
		if (cmp < 0) current.left = add(current.left, item);
		else if (cmp > 0) current.right = add(current.right, item);
		return current;
	}

	public T find(T item) {
		return find(this.root, item);
	}

	private T find(BSTNode<T> current, T item) {
		if (current == null) return null;
		int cmp = item.compareTo(current.nodeValue);
		if (cmp == 0) return current.nodeValue;
		if (cmp < 0) return find(current.left, item);
		return find(current.right, item);
	}

	private String toString(BSTNode<T> current) {
		if (current == null) return "";
		return toString(current.left) + current.nodeValue.toString() + " " + toString(current.right);
	}

	public String displayTree() {
		return displayTree(this.root, 0);
	}

	private String displayTree(BSTNode<T> current, int level) {
		if (current == null) return "";
		String res = displayTree(current.right, level + 1);
		res += "   ".repeat(level) + current.nodeValue + "\n";
		res += displayTree(current.left, level + 1);
		return res;
	}

	public ArrayList<T> toArray() {
		ArrayList<T> a = new ArrayList<>();
		toArray(this.root, a);
		return a;
	}

	private void toArray(BSTNode<T> current, ArrayList<T> a) {
		if (current == null) return;
		toArray(current.left, a);
		a.add(current.nodeValue);
		toArray(current.right, a);
	}

	@Override
	public String toString() {
		return toString(this.root);
	}

	@Override
	public Iterator<T> iterator() {
		return this.toArray().iterator();
	}

	public int getNumLeaves() {
		return getNumLeaves(this.root);
	}

	private int getNumLeaves(BSTNode<T> current) {
		if (current == null) return 0;
		// Corregido: && en lugar de || (Ejercicio 4)
		if (current.left == null && current.right == null) return 1;
		return getNumLeaves(current.left) + getNumLeaves(current.right);
	}
}