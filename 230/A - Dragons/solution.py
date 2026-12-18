strength, n = map(int,input().split())
arr = []
for _ in range(n):
    x,y = map(int,input().split())
    arr.append((x,y))
arr.sort()
for x,y in arr:
    if strength <= x:
        print("NO")
        break
    strength += y
else:
    print("YES")