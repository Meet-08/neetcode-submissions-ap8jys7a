class TimeMap {
    record Entry(String value, Integer timestamp) {}

    Map<String, List<Entry>> table;

    public TimeMap() {
        table = new HashMap<>();
    }

    public void set(String key, String value, int timestamp) {
        table.computeIfAbsent(key, k -> new ArrayList<>()).add(new Entry(value, timestamp));
    }

    public String get(String key, int timestamp) {
        List<Entry> arr = table.getOrDefault(key, new ArrayList<>());
        if (arr.isEmpty())
            return "";

        int i = 0;
        int j = arr.size() - 1;
        Entry res = null;

        while (i <= j) {
            int m = i + (j - i) / 2;
            Entry e = arr.get(m);
            if (e.timestamp() == timestamp)
                return e.value;

            if (e.timestamp() < timestamp) {
                res = e;
                i = m + 1;
            } else {
                j = m - 1;
            }
        }

        return res != null ? res.value() : "";
    }
}
