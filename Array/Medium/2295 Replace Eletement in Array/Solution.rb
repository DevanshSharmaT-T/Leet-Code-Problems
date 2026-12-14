def array_change(nums, operations)
    return [] if nums.empty?
    p = {}

    nums.each_with_index do |v, i|
        p[v] = i
    end

    operations.each do |old, new_val|
        index = p[old]

        nums[index] = new_val

        p.delete(old)
        p[new_val] = index
    end
    puts nums.inspect
    nums
end

puts array_change([1, 2, 4, 6], [[1, 3], [4, 7], [6, 1]])