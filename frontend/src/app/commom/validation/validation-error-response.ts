export interface ValidationErrorResponse{

    timestamp: Date;
    status : number;
    error: string; 
    invalidData: invalidData[]


}


export interface invalidData{
    field: string;
    error: string; 
}