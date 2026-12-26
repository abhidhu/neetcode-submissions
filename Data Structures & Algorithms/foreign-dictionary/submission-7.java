class Solution {
    public String foreignDictionary(String[] words) {
      StringBuilder result = new StringBuilder();
      if(words.length==1){
        Set<Character> chars = new HashSet<>();
        for(int i=0; i<words[0].length(); i++){
            chars.add(words[0].charAt(i));
        }
        for(char c : chars){
            result.append(c);
        }
        return result.toString();
      }
      Map<Character, Set<Character>> graph = new HashMap<>();

      for(int i=1; i<words.length; i++) {
        String first = words[i-1];
        String sec = words[i];
        int index = 0;
        while(index < first.length() && index < sec.length()) {
            if(first.charAt(index) != sec.charAt(index)){
                graph.computeIfAbsent(first.charAt(index), k -> new HashSet<>()).add(sec.charAt(index));
                break;
            }
            index++;
        }
        if(sec.length() < first.length() && sec.length()==index){
            return "";// wrong ans
        }
      }

      Map<Character, Integer> in = new HashMap<>();
      Map<Character, Integer> out = new HashMap<>();

      for(char c : graph.keySet()){
        Set<Character> edges = graph.get(c);
        for(char edge : edges){
            in.put(edge, in.getOrDefault(edge, 0)+1);
            out.put(c, out.getOrDefault(c, 0)+1);
        }
      }

      Set<Character> chars = new HashSet<>();
      for(int i=0; i<words.length; i++) {
        String str = words[i];
        for(int index =0; index<str.length(); index++){
            chars.add(str.charAt(index));
        }
      }

      ArrayDeque<Character> order = new ArrayDeque<>();
      for(char c : chars) {
        if(!in.containsKey(c) || in.get(c)==0){
            order.offerLast(c);
        }
      }

      while(!order.isEmpty()){
        char c = order.pollFirst();
        Set<Character> edges = graph.get(c);
        result.append(c);
        if(edges != null){
            for(char edge : edges){
                in.put(edge, in.get(edge)-1);
                if(in.get(edge)==0){
                    order.offerLast(edge);
                }
            }
        }
      }

      if(result.length() < chars.size()){
        return "";
      }
      return result.toString();
    }
}
