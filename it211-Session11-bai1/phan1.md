Phần 1 — Phân tích logic lỗi
1. Lỗi tính phí theo cân nặng số lẻ

Quy tắc nghiệp vụ nói:

Mỗi kg tiếp theo hoặc phân số của kg tính thêm 10.000 VND.

Nghĩa là nếu gói hàng nặng hơn 1kg, phần vượt quá 1kg phải được làm tròn lên.

Ví dụ:

Cân nặng	Phần vượt 1kg	Số kg tính thêm đúng	Phí cân nặng đúng
1kg	0	0	50.000
1.5kg	0.5	1	60.000
2kg	1	1	60.000
2.3kg	1.3	2	70.000
3kg	2	2	70.000

Nhưng mã hiện tại đang dùng:

Math.floor(weightKg - 1)

Math.floor() làm tròn xuống, nên:

Math.floor(1.5 - 1) = Math.floor(0.5) = 0

Vì vậy hệ thống tính phí cho 1.5kg là:

50000 + 0 * 10000 = 50000

Trong khi đúng phải là:

50000 + 1 * 10000 = 60000

Lỗi logic là: dùng Math.floor() thay vì Math.ceil() cho phần cân nặng vượt quá 1kg.

2. Phân tích khoảng cách ở ngưỡng biên 10km, 49km, 50km

Quy tắc nghiệp vụ:

distance < 10km       => không tính thêm phí
10km <= distance < 50 => 5.000 VND/km
distance >= 50km      => 4.000 VND/km

Mã hiện tại:

if (distanceKm < 10) {
distanceFee = 0;
} else if (distanceKm < 50) {
distanceFee = distanceKm * 5000;
} else {
distanceFee = distanceKm * 4000;
}

Về điều kiện biên, đoạn này đang đúng:

Khoảng cách	Nhánh xử lý	Phí khoảng cách
9km	< 10	0
10km	>= 10 && < 50	10 * 5.000 = 50.000
49km	>= 10 && < 50	49 * 5.000 = 245.000
50km	>= 50	50 * 4.000 = 200.000

Nếu hệ thống đang tính sai ở 49km hoặc 50km, lỗi thường đến từ một trong các nguyên nhân sau:

distanceKm <= 10
distanceKm <= 50
distanceKm < 49
distanceKm > 50

Tuy nhiên, với mã nguồn bạn đưa, phần điều kiện khoảng cách đã đúng với nghiệp vụ. Ta vẫn nên viết test cho các giá trị biên 10km, 49km, 50km để bảo vệ logic này khỏi bị sửa sai sau này.