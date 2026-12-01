class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
      PriorityQueue<Integer> heap = new PriorityQueue<>(new Comp(x));
      for(int i:arr) {
        heap.offer(i);
        if(heap.size() > k) {
          heap.poll();
        }
      }
      List<Integer> res = new ArrayList<>(heap);
      Collections.sort(res);
      return res;
    }
}

class Comp implements Comparator<Integer>{
  int x;
  public Comp(int x) {
    this.x = x;
  }
  public int compare(Integer a, Integer b) {
    int diff = Math.abs(b-x) - Math.abs(a-x);
    if(diff == 0) {
      return b-a;
    }
    return diff;
  }
}
