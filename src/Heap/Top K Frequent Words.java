class Comp implements Comparator<Map.Entry<String,Integer>> {
  public int compare(Map.Entry<String,Integer> a, Map.Entry<String,Integer> b) {
    if(a.getValue().equals(b.getValue())) {
      return b.getKey().compareTo(a.getKey());
    }
    return a.getValue()-b.getValue();
  }
}
class Solution {
    public List<String> topKFrequent(String[] a, int k) {
        Map<String, Integer> map = new HashMap<>();

        for(String i: a) {
          map.put(i,map.getOrDefault(i,0)+1);
        } 
        
        PriorityQueue<Map.Entry<String,Integer>> heap = new PriorityQueue<>(new Comp());

        for(Map.Entry<String,Integer> it: map.entrySet()) {
          heap.offer(it);
          if(heap.size() > k) {
            heap.poll();
          }
        }
        List<String> res = new ArrayList<>();
        while(!heap.isEmpty()) {
          res.add(0,heap.poll().getKey());
        }
       //  Collections.reverse(res);

        return res;
    }
}
