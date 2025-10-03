<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
	pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Student Management</title>
<script src="jq.js"></script>
<script src="https://cdn.jsdelivr.net/npm/popper.js@1.12.9/dist/umd/popper.min.js" crossorigin="anonymous"></script>
<script src="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/js/bootstrap.min.js" crossorigin="anonymous"></script>
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@4.0.0/dist/css/bootstrap.min.css" crossorigin="anonymous">
<script src="Ajax.js"></script>
</head>
<body>

<!-- Button trigger modal -->
<button type="button" class="btn btn-primary mb-3" id="modalbtn"> Add Student</button>

<!-- Search input -->
<input type="text" id="str" class="form-control mb-3" placeholder="Search Student...">

<!-- Student Table -->
<table class="table table-bordered table-striped">
    <thead class="thead-dark">
        <tr>
            <th scope="col">ID</th>
            <th scope="col">Name</th>
            <th scope="col">Course</th>
            <th scope="col">Fees</th>
            <th scope="col">Actions</th>
        </tr>
    </thead>
    <tbody id="studentdata">
     
    </tbody>
</table>

<!-- Modal -->
<div class="modal fade" id="exampleModal" tabindex="-1" role="dialog"
	aria-labelledby="exampleModalLabel" aria-hidden="true">
	<div class="modal-dialog" role="document">
		<div class="modal-content">
			<div class="modal-header">
				<h5 class="modal-title" id="exampleModalLabel">Student Form</h5>
				<button type="button" class="close" data-dismiss="modal"
					aria-label="Close">
					<span aria-hidden="true">&times;</span>
				</button>
			</div>
			<div class="modal-body">
				<form id="formid">
					<!-- Hidden input for student ID (used for update) -->
					<input type="hidden" name="sid" id="sid">

					<div class="form-group">
						<label for="sname">Student Name</label>
						<input type="text" class="form-control" id="sname" name="sname" placeholder="Enter name">
					</div>
					<div class="form-group">
						<label for="scourse">Student Course</label>
						<input type="text" class="form-control" id="scourse" name="scourse" placeholder="Enter Course">
					</div>
					<div class="form-group">
						<label for="sfees">Student Fees</label>
						<input type="text" class="form-control" id="sfees" name="sfees" placeholder="Enter Fees">
					</div>
				</form>
			</div>
			<div class="modal-footer">
				<button type="button" class="btn btn-primary" id="savebtn">Save</button>
			</div>
		</div>
	</div>
</div>


</body>
</html>