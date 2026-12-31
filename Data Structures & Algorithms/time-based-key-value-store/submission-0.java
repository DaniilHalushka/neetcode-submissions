class TimeMap {
    private static class Node {
        private final String value;
        private final int timestamp;

        public Node(String value, int timestamp) {
            this.value = value;
            this.timestamp = timestamp;
        }
    }

    private final HashMap<String, List<Node>> mapStore;

    public TimeMap() {
        mapStore = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        mapStore.computeIfAbsent(key, k -> new ArrayList<Node>()).add(new Node(value, timestamp));
    }

    public String get(String key, int timestamp) {
        List<Node> nodes = mapStore.getOrDefault(key, Collections.emptyList());
        String result = "";

        int left = 0, right = nodes.size() - 1;

        while (left <= right) {
            int middle = left + (right - left) / 2;

            if (nodes.get(middle).timestamp <= timestamp) {
                result = nodes.get(middle).value;
                left = middle + 1;
            } else {
                right = middle - 1;
            }
        }

        return result;
    }
}