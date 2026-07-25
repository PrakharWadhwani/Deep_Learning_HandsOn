# AWS EC2 & S3 Infrastructure Manifest (Terraform)
provider "aws" {
  region = "us-east-1"
}

# S3 Bucket for Course Media & Artifacts
resource "aws_s3_bucket" "course_assets" {
  bucket = "javafse-course-portal-assets-2026"
}

resource "aws_s3_bucket_public_access_block" "assets_access" {
  bucket = aws_s3_bucket.course_assets.id

  block_public_acls       = true
  block_public_policy     = true
  ignore_public_acls      = true
  restrict_public_buckets = true
}

# Security Group for EC2 Web Server
resource "aws_security_group" "web_sg" {
  name        = "javafse-web-sg"
  description = "Allow HTTP and SSH inbound"

  ingress {
    from_port   = 80
    to_port     = 80
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  ingress {
    from_port   = 22
    to_port     = 22
    protocol    = "tcp"
    cidr_blocks = ["0.0.0.0/0"]
  }

  egress {
    from_port   = 0
    to_port     = 0
    protocol    = "-1"
    cidr_blocks = ["0.0.0.0/0"]
  }
}

# EC2 Instance
resource "aws_instance" "web_server" {
  ami           = "ami-0c7217cdde317cfec" # Amazon Linux 2023
  instance_type = "t2.micro"
  security_groups = [aws_security_group.web_sg.name]

  tags = {
    Name = "JavaFSE-Angular-Host"
  }
}
