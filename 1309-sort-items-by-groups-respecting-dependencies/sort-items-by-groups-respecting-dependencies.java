
import java.util.*;

class Solution {

    public int[] sortItems(int n, int m, int[] group,
                           List<List<Integer>> beforeItems) {

        // Step 1: Give every ungrouped item its own group
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m;
                m++;
            }
        }

        // Step 2: Create two graphs
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groupGraph = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
        }

        for (int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
        }

        // Step 3: Create indegree arrays
        int[] itemIndegree = new int[n];
        int[] groupIndegree = new int[m];

        // Step 4: Build the graphs
        for (int i = 0; i < n; i++) {

            for (int prev : beforeItems.get(i)) {

                // Item dependency: prev -> i
                itemGraph.get(prev).add(i);
                itemIndegree[i]++;

                // Group dependency
                if (group[prev] != group[i]) {

                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        // Step 5: Topological sort for items
        List<Integer> itemOrder =
            topologicalSort(itemGraph, itemIndegree);

        // Step 6: Topological sort for groups
        List<Integer> groupOrder =
            topologicalSort(groupGraph, groupIndegree);

        // Step 7: Check for cycles
        if (itemOrder.size() != n ||
            groupOrder.size() != m) {

            return new int[0];
        }

        // Step 8: Put items into their respective groups
        List<List<Integer>> groupedItems = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            groupedItems.add(new ArrayList<>());
        }

        for (int item : itemOrder) {
            groupedItems.get(group[item]).add(item);
        }

        // Step 9: Build final answer
        int[] answer = new int[n];
        int index = 0;

        for (int g : groupOrder) {

            for (int item : groupedItems.get(g)) {

                answer[index] = item;
                index++;
            }
        }

        return answer;
    }

    // Topological sorting using Kahn's Algorithm
    private List<Integer> topologicalSort(
        List<List<Integer>> graph,
        int[] indegree) {

        Queue<Integer> queue = new LinkedList<>();

        List<Integer> result = new ArrayList<>();

        // Add nodes having indegree 0
        for (int i = 0; i < indegree.length; i++) {

            if (indegree[i] == 0) {
                queue.offer(i);
            }
        }

        // Process the queue
        while (!queue.isEmpty()) {

            int current = queue.poll();

            result.add(current);

            for (int neighbour : graph.get(current)) {

                indegree[neighbour]--;

                if (indegree[neighbour] == 0) {
                    queue.offer(neighbour);
                }
            }
        }

        return result;
    }
}
