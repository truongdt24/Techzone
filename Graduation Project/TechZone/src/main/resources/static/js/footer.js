function footer() {
    let str = `
        <div class="container">
            <div class="row">
        
                <div class="col-md-3">
                    <h6 class="fw-bold">ABOUT Tech Zone</h6>
                    <ul class="list-unstyled">
                        <li><a href="#" class="text-decoration-none text-dark">About Us</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Careers</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Black Friday 2024</a></li>
                    </ul>
                </div>
        
                <div class="col-md-3">
                    <h6 class="fw-bold">POLICIES</h6>
                    <ul class="list-unstyled">
                        <li><a href="#" class="text-decoration-none text-dark">Warranty Policy</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Shipping Policy</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Privacy Policy</a></li>
                    </ul>
                </div>
        
                <div class="col-md-3">
                    <h6 class="fw-bold">INFORMATION</h6>
                    <ul class="list-unstyled">
                        <li><a href="#" class="text-decoration-none text-dark">Store Locations</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Shopping Guide</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Payment Guide</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Installment Guide</a></li>
                        <li><a href="#" class="text-decoration-none text-dark">Warranty Address Lookup</a></li>
                    </ul>
                </div>
        
                <div class="col-md-3">
                    <h6 class="fw-bold">SUPPORT HOTLINE (8:00 AM - 9:00 PM)</h6>
                    <ul class="list-unstyled">
                        <li>Sales: <a href="tel:19005301" class="text-primary">1900.5301</a></li>
                        <li>Warranty: <a href="tel:19005325" class="text-primary">1900.5325</a></li>
                        <li>Complaints: <a href="tel:18006173" class="text-primary">1800.6173</a></li>
                        <li>Email: <a href="vuongtuan1357@gmail.com" class="text-primary">cskh@techzone.com</a></li>
                    </ul>
                </div>
            </div>
        </div>
    
            <hr>

            <div class="d-flex justify-content-center my-3">
                <a href="#" class="btn btn-outline-secondary btn-sm mx-1"><i class="fab fa-facebook-f"></i></a>
                <a href="#" class="btn btn-outline-secondary btn-sm mx-1"><i class="fab fa-youtube"></i></a>
                <a href="#" class="btn btn-outline-secondary btn-sm mx-1"><i class="fab fa-tiktok"></i></a>
            </div>
        </div>
    `;

    return str;
}

document.getElementById('footer').innerHTML = footer();