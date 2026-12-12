class MyHashSet {
    List<Integer> list = new ArrayList<>();

    public MyHashSet() {}

    private boolean isExists(int key) {
        for (var a : list) {
            if (a == key)
                return true;
        }
        return false;
    }

    public void add(int key) {
        if (!isExists(key)) {
            list.add(key);
        }
    }

    public void remove(int key) {
        System.out.println(list);
        list.remove(Integer.valueOf(key));
    }

    public boolean contains(int key) {
        return isExists(key);
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */