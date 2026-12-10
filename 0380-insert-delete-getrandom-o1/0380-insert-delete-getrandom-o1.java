class RandomizedSet {
    HashMap<Integer, Integer> m;
    ArrayList<Integer> l;
    Random r;
    public RandomizedSet() {
        m=new HashMap<>();
        l=new ArrayList<>();
        r=new Random();
    }
    
    public boolean insert(int val) {
        if (m.containsKey(val)) return false;
        m.put(val, l.size());
        l.add(val);
        return true;
    }
    
    public boolean remove(int val) {
        if (!m.containsKey(val)) return false;
        int ind=m.get(val);
        int v=l.get(l.size()-1);
        l.set(ind,v);
        m.put(v,ind);
        l.remove(l.size()-1);
        m.remove(val);
        return true;
    }
    
    public int getRandom() {
        return l.get(r.nextInt(l.size()));

    }
}

/**
 * Your RandomizedSet object will be instantiated and called as such:
 * RandomizedSet obj = new RandomizedSet();
 * boolean param_1 = obj.insert(val);
 * boolean param_2 = obj.remove(val);
 * int param_3 = obj.getRandom();
 */