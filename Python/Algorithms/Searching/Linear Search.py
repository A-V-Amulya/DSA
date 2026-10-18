N, Key = map(int, input().split())
Array = list(map(int, input().split()))[:N]
def linear_search(Array, Key):
    for i in range(len(Array)):
        if Array[i] == Key:
            return i
    return -1
Result = linear_search(Array, Key)
if Result == -1:
    print(f"{Key} is not found in the Array.")
else:
    print(f"{Key} is found at index {Result}.")