
class Solution {
    public List<Integer> busiestServers(int k, int[] arrival, int[] load) {
        int n = arrival.length;
        int[] count = new int[k];

        // Min-heap of {endTime, serverId} for busy servers
        PriorityQueue<int[]> busy = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));

        // Sorted set of available server IDs
        TreeSet<Integer> available = new TreeSet<>();
        for (int i = 0; i < k; i++) {
            available.add(i);
        }

        for (int i = 0; i < n; i++) {
            int start = arrival[i];
            int end = start + load[i];

            // Free all servers whose tasks have finished by `start`
            while (!busy.isEmpty() && busy.peek()[0] <= start) {
                available.add(busy.poll()[1]);
            }

            if (available.isEmpty()) {
                continue; // Drop request
            }

            int target = i % k;
            Integer server = available.ceiling(target);
            if (server == null) {
                server = available.first();
            }

            available.remove(server);
            busy.offer(new int[]{end, server});
            count[server]++;
        }

        int maxRequests = 0;
        for (int c : count) {
            if (c > maxRequests) {
                maxRequests = c;
            }
        }

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < k; i++) {
            if (count[i] == maxRequests) {
                result.add(i);
            }
        }
        return result;
    }
}