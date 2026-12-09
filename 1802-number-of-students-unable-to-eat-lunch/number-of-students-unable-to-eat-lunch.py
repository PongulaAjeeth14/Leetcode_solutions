from collections import deque

class Solution:

    def countStudents(self, students, sandwiches):

        q = deque(students)

        i = 0
        attempts = 0

        while q and attempts < len(q):

            if q[0] == sandwiches[i]:

                q.popleft()
                i += 1
                attempts = 0

            else:

                student = q.popleft()
                q.append(student)
                attempts += 1

        return len(q)