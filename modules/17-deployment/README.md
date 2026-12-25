[Home](../../README.md) · [Study guide](../../GUIDE.md)

# Packaging and deployment

Build the application before packaging the container image.

## Worked example

Run `mvn -pl projects/employee-api package` then `docker build -t staff-lab projects/employee-api`. The Dockerfile keeps the loopback-only binding.

## Try it

Can a browser on the host reach the container by default?

<details><summary>Solution and interview takeaway</summary>

No. Use the documented local Maven command for the interactive lab. Container networking and production deployment are separate topics.

</details>
