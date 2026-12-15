//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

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

    LRUCache lruCache = new LRUCache(3);
    lruCache.put(3, 1);
    lruCache.put(7, 2);
    lruCache.put(3, 1);
    System.out.println(lruCache);
}
