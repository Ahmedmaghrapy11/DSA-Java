//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import java.util.PriorityQueue;

public static void main(String[] args) {
//    int[] arr = new int[5];
//    int[] arr2 = {5, 2, 9};
//    int n = arr.length;
//    System.out.println(n);
//    Arrays.sort(arr2);
//    for (int i = 0; i < n; i++) {
//        System.out.println(arr[i]);
//    }
//    for (int i = 0; i < arr2.length; i++) {
//        System.out.println(arr2[i]);
//    }
//    Arrays.fill(arr, 11);
//    for (int i = 0; i < n; i++) {
//        System.out.println(arr[i]);
//    }
//    =========================================================================
//    List<Integer> list = new ArrayList<>();
//    for (int i = 0; i < 10; i++) {
//        list.add(i + 5);
//    }
//    System.out.println(list);
//    System.out.println(list.size());
//    System.out.println(list.get(2));
//    =========================================================================
//    String s = "hellozz";
//    System.out.println(s.length());
//    System.out.println(s.charAt(0));
//    System.out.println(s.substring(1, 3));
//    char[] cs = s.toCharArray();
//    System.out.println(cs);
//    String back = new String(cs);
//    System.out.println(back);
//    =========================================================================
//    StringBuilder sb = new StringBuilder();
//    sb.append('a').append(42);
//    System.out.println(sb);
//    sb.reverse();
//    System.out.println(sb);
//    sb.setCharAt(0, 'z');
//    System.out.println(sb);
//    sb.deleteCharAt(sb.length() - 1);
//    System.out.println(sb);
//    String result = sb.toString();
//    System.out.println(result);
//    =========================================================================
//    System.out.println(Integer.MAX_VALUE);
//    =========================================================================
//    Map<String, Integer> map = new HashMap<>();
//    map.put("a", 1);
//    System.out.println(map.get("a"));
//    System.out.println(map.get("zzz"));
//    System.out.println(map.getOrDefault("zzz", 0));
//    System.out.println(map.containsKey("a"));
//    map.remove("a");
//    System.out.println(map.size());
//    System.out.println(map.isEmpty());
//    System.out.println("---------------------------------");
//    String[] words = {"Ahmad", "Anwar", "Mohannad", "Ali", "Mohannad", "Anwar", "Mohannad"};
//    for (String w : words) map.put(w, map.getOrDefault(w, 0) + 1);
//    System.out.println(map);
//    counting
//    for (String w : words) map.merge(w, 1, Integer::sum);
//    System.out.println(map);
//    grouping
//    Map<String, List<String>> groups = new HashMap<>();
//    for (String key : words) {
//        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(key);
//    }
//    System.out.println(groups);
//    iterating
//    System.out.println(map.entrySet());
//    for (Map.Entry<String, Integer> e : map.entrySet()) {
//        String k = e.getKey(); int v = e.getValue();
//        System.out.println(k + ": " + v);
//    }
//    for (String k : map.keySet()) {
//        System.out.println(k);
//    }
//    for (int val : map.values()) {
//        System.out.println(val);
//    }
//    =========================================================================
//    HashSet
//    Set<Integer> seen = new HashSet<>();
//    System.out.println(seen.add(5));
//    System.out.println(seen.contains(5));
//    System.out.println(seen.remove(5));
//    System.out.println(seen.remove(6));
//    seen.add(6);
//    String word = "helloo";
//    Map<Character, Integer> count = new HashMap<>();
//    for (int i = 0; i < word.length(); i++) {
//        count.put(word.charAt(i), count.getOrDefault(word.charAt(i), 0) + 1);
//    }
//    System.out.println(count);
//    System.out.println(count.get("missing"));
//    int target = 5;
//    int[] arr = {1, 2, 3, 4, 5};
//    Map<Integer, Integer> map = new HashMap<>();
//    for (int i = 0; i < arr.length; i++) {
//        map.put(arr[i], i);
//    }
//    for (int i = 0; i < arr.length; i++) {
//        int diff = target - arr[i];
//        if (map.containsKey(diff) && map.get(diff) != i) {
//            return new int[]{i, map.get(diff)};
//        }
//    }
//    return new int[]{};
//    String s = "eat", v = "xea";
//    char[] arrS = s.toCharArray();
//    char[] arrV = v.toCharArray();
//    Arrays.sort(arrS);
//    Arrays.sort(arrV);
//    String sortedS = new String(arrS);
//    String sortedV = new String(arrV);
//    boolean result;
//    if (sortedS.equals(sortedV)) {
//        result = true;
//    } else {
//        result = false;
//    }
//    System.out.println(result);

//    LRUCache lruCache = new LRUCache(3);
//    lruCache.put(3, 1);
//    lruCache.put(7, 2);
//    lruCache.put(3, 1);
//    System.out.println(lruCache);

//    int[] arr = {17,18,5,4,6,1};
//    for (int i = 0; i < arr.length; i++) {
//        if (i == arr.length - 1) {
//            arr[i] = -1;
//        }
//        int max = arr[i];
//        for (int j = i + 1; j < arr.length; j++) {
//            max = Math.max(arr[j], max);
//        }
//        arr[i] = max;
//    }

//    String[] words = {"ahmad", "mohannad", "ammar", "mahmoud"};
//    Map<String, List> groups = new HashMap<>();
//    String key = "something";
//    for (String w : words) {
//        if (!groups.containsKey(key)) {
//            groups.put(key, new ArrayList<>());
//        }
//        groups.get(key).add(w);
//    Or
//        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
//    }
//    System.out.println(groups);

//    String[] strs = {"eat", "aet", "tea", "aet"};
//    System.out.println(groupAnagrams(strs));

//    Deque<Integer> stack = new ArrayDeque<>();
//    stack.push(1);
//    stack.push(2);
//    stack.push(3);
//
//    System.out.println(stack.peek());
//    System.out.println(stack.peekFirst());
//    System.out.println(stack.peekLast());
//    System.out.println(stack.pop());
//    System.out.println(stack.pop());
//    System.out.println(stack.pop());
//    System.out.println(stack.isEmpty());

//    Queue<Integer> queue = new ArrayDeque<>();
//    queue.offer(1);
//    queue.offer(2);
//    queue.offer(3);
//    queue.offer(4);
//    System.out.println(queue);
//    System.out.println(queue.peek());
//    System.out.println(queue.poll());
//    System.out.println(queue.poll());
//    System.out.println(queue.poll());
//    System.out.println(queue.size());
//    boolean isValidParentheses;
//    String s = "([]{}]";
//    Deque<Character> stack = new ArrayDeque<>();
//    for (int i = 0; i < s.length(); i++) {
//        char c = s.charAt(i);
//        if (c == '{' || c == '(' || c == '[') {
//            stack.push(c);
//        } else {
//            if (stack.isEmpty()) isValidParentheses = false;
//            char top = stack.pop();
//            if (c == ')' && top != '(') isValidParentheses = false;
//            if (c == '}' && top != '{') isValidParentheses = false;
//            if (c == ']' && top != '[') isValidParentheses = false;
//        }
//    }
//    isValidParentheses = stack.isEmpty();
//    System.out.println(isValidParentheses);

//    int[] arr = {5,10,7};
//    Arrays.sort(arr);
//    System.out.println(Arrays.toString(arr));
//    List<Integer> list = new ArrayList<>(List.of(5,2,1));
//    list.sort(null);
//    System.out.println(list);
//    Collections.sort(list);
//    String[] words = {"pear", "fig", "apple", "orange"};
//    Arrays.sort(words);
//    System.out.println(Arrays.toString(words));
//    Arrays.sort(words, (x, y) -> x.length() - y.length());
//    System.out.println(Arrays.toString(words));
//    Arrays.sort(words, (x, y) -> y.length() - x.length());
//    System.out.println(Arrays.toString(words));
//    int[][] intervals = {{5,6},{1,3},{2,4}};
//    Arrays.sort(intervals, (x, y) -> Integer.compare(x[0], y[0]));
//    System.out.println(Arrays.deepToString(intervals));
//    list.sort((x, y) -> y -x);
//    list.sort(Collections.reverseOrder());
//    System.out.println(list);
//    Arrays.sort(words, Comparator.comparingInt(String::length).thenComparing(Comparator.reverseOrder()));
//    System.out.println(Arrays.toString(words));

    PriorityQueue<Integer> minHeap = new PriorityQueue<>();
    minHeap.offer(5);
    minHeap.offer(1);
    minHeap.offer(3);
    System.out.println(minHeap);
    System.out.println(minHeap.peek());
    System.out.println(minHeap.poll());
    System.out.println(minHeap.poll());
    System.out.println(minHeap.poll());
    System.out.println(minHeap);

    PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    PriorityQueue<int[]> pq = new PriorityQueue<>((x, y) -> Integer.compare(x[0], y[0]));

//    Top Kth Largest
    int[] nums = {5,2,4,6,7};
    PriorityQueue<Integer> heap = new PriorityQueue<>();
    for (int x : nums) {
        heap.offer(x);
        if (heap.size() > 5) heap.poll();
    }
}

//public static List<List<String>> groupAnagrams(String[] strs) {
//    Map<String, List<String>> groups = new HashMap<>();
//    for (String w : strs) {
//        char[] cs = w.toCharArray();
//        Arrays.sort(cs);
//        String key = new String(cs);
//        groups.computeIfAbsent(key, k -> new ArrayList<>()).add(w);
//    }
//    return new ArrayList<>(groups.values());
//}