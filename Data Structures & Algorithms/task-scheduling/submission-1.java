class Solution {
    public int leastInterval(char[] tasks, int n) {
        Map<Character, Integer> frequency = new HashMap<>();
        for (char ch : tasks) {
            frequency.put(ch, frequency.getOrDefault(ch,0) + 1);
        }

        PriorityQueue<Integer> taskList = new PriorityQueue<>(Collections.reverseOrder());
        taskList.addAll(frequency.values());

        Queue<int[]> cooldown = new LinkedList<>();
        
        int time = 0;
        while (!taskList.isEmpty() || !cooldown.isEmpty()) {
            while (!cooldown.isEmpty() && cooldown.peek()[1] <= time) {
                taskList.add(cooldown.poll()[0]);
            }
            if (taskList.isEmpty()) {
                time++ ;
                continue;
            }
            int freqTask = taskList.remove();
            if (freqTask - 1 > 0) {
                cooldown.add(new int[]{freqTask-1, time + n + 1});
            }
        
            time++;
        }

        return time;
    }
}
