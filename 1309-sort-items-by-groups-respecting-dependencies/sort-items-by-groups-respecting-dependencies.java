class Solution {
    public List<Integer>topoSort(Map<Integer, List<Integer>> adj, int[] indegree){
       Queue<Integer>q = new ArrayDeque<>();
       for(int i = 0; i < indegree.length; i++){
           if(indegree[i] == 0){
              q.offer(i);
           }
       }
       List<Integer>result = new ArrayList<>();
       while(!q.isEmpty()){
        Integer curr = q.poll();
        result.add(curr);

        for(Integer v : adj.get(curr)){
            indegree[v]--;

            if(indegree[v] == 0){
                q.offer(v);
            }
        }
       }
       return result.size() == adj.size() ? result : new ArrayList<>();
    }
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        for(int i = 0; i < group.length; i++){
            if(group[i] == -1){
                group[i] = m++;
            }
        }

        Map<Integer,List<Integer>>itemGraph = new HashMap<>();
        int []itemIndegree = new int[n];
        for(int i = 0; i < n; i++){
            itemGraph.put(i,new ArrayList<>());
        }

        Map<Integer,List<Integer>>groupGraph = new HashMap<>();
        int []groupIndegree = new int[m];
        for(int i = 0; i < m; i++){
            groupGraph.put(i,new ArrayList<>());
        }
        for(int i = 0; i < n; i++){
            for(int prev : beforeItems.get(i)){
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                if(group[i] != group[prev]){
                    int prevItemGroup = group[prev];
                    int currentItemGroup = group[i];

                    groupGraph.get(prevItemGroup).add(currentItemGroup);
                    groupIndegree[currentItemGroup]++;
                }
            }
        }
        List<Integer> itemOrder  = topoSort(itemGraph, itemIndegree);
        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree);

        Map<Integer,List<Integer>>groupToItemsInOrder = new HashMap<>();
        for(Integer item : itemOrder){
            int itemGroup = group[item];
            groupToItemsInOrder.computeIfAbsent(itemGroup,k->new ArrayList<>()).add(item);
        }

        List<Integer>answerList = new ArrayList<>();
        for(int groupIndex : groupOrder){
            answerList.addAll(groupToItemsInOrder.getOrDefault(groupIndex,new ArrayList<>()));

        }

        int ans[] = new int[answerList.size()];
        for(int i = 0; i < answerList.size(); i++){
            ans[i] = answerList.get(i);
        }

return ans;
    }
}